package com.ss.speechtotext.controller;

import com.ss.speechtotext.services.TranscribeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/transcribe")
public class TranscribeController {

    private static final Logger log = LoggerFactory.getLogger(TranscribeController.class);
    private final TranscribeService transcribeService;

    public TranscribeController(TranscribeService transcribeService) {
        this.transcribeService = transcribeService;
    }

    @PostMapping
    public String transcribeAudio(@RequestParam("file") MultipartFile audioFile) throws IOException {
        String transcribedAudio = transcribeService.transcribeAudio(audioFile);
        log.info("Transcription completed successfully."+ " Transcribed text: {}", transcribedAudio);
        return transcribedAudio;
    }
}
