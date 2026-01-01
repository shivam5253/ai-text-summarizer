package com.example.ai_text_summarizer_backend.service;

import com.example.ai_text_summarizer_backend.dto.SummarizeRequestDto;
import com.example.ai_text_summarizer_backend.dto.SummarizeResponseDto;

public interface SummarizeService {
    SummarizeResponseDto summarizeText(SummarizeRequestDto requestDto);

}
