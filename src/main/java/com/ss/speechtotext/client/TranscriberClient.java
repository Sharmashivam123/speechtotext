package com.ss.speechtotext.client;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class TranscriberClient {

    private final RestTemplate restTemplate;

    public TranscriberClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // Minimal implementation for multipart file resource
    static class MultiPartInputStreamFileResource extends InputStreamResource {
        private final String filename;
        private final long contentLength;

        public MultiPartInputStreamFileResource(java.io.InputStream inputStream, String filename, long contentLength) {
            super(inputStream);
            this.filename = filename;
            this.contentLength = contentLength;
        }

        @Override
        public String getFilename() {
            return this.filename;
        }

        @Override
        public long contentLength() {
            return this.contentLength;
        }
    }

    public String transcribeAudio(MultipartFile audioFile) throws IOException {
        String pythonApiUrl = "http://127.0.0.1:8000/transcribe/";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", new MultiPartInputStreamFileResource(
                audioFile.getInputStream(),
                audioFile.getOriginalFilename(),
                audioFile.getSize()
        ));

        HttpEntity<MultiValueMap<String, Object>> requestEntity =
                new HttpEntity<>(body, headers);

        return restTemplate.postForEntity(pythonApiUrl, requestEntity, String.class).getBody();
    }
}
