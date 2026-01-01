package com.example.ai_text_summarizer_backend.dto;

public class SummarizeResponseDto {
    private Long id;
    private String summary;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }
}
