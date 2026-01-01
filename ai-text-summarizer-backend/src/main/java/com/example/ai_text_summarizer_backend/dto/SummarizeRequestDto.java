package com.example.ai_text_summarizer_backend.dto;

public class SummarizeRequestDto {
    private String text;

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
