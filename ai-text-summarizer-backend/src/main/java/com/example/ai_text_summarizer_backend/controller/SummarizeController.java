package com.example.ai_text_summarizer_backend.controller;

import com.example.ai_text_summarizer_backend.dto.SummarizeRequestDto;
import com.example.ai_text_summarizer_backend.dto.SummarizeResponseDto;
import com.example.ai_text_summarizer_backend.service.SummarizeService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/summaries")
@CrossOrigin(origins = "*")
public class SummarizeController {

    private final SummarizeService summarizeService;

    public SummarizeController(SummarizeService summarizeService) {
        this.summarizeService = summarizeService;
    }

    @PostMapping
    public SummarizeResponseDto summarize(
            @RequestBody SummarizeRequestDto requestDto) {

        return summarizeService.summarizeText(requestDto);
    }
}