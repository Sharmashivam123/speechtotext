package com.ss.speechtotext.services;

import com.ss.speechtotext.client.TranscriberClient;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class TranscribeService {

    private final TranscriberClient client;

    public TranscribeService(TranscriberClient client) {
        this.client = client;
    }

    public String transcribeAudio(MultipartFile audioFile) throws IOException {
        return "Transcribed text for file: " + client.transcribeAudio(audioFile);
    }
}
