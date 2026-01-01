package com.example.ai_text_summarizer_backend.service.impl;

import com.example.ai_text_summarizer_backend.dto.SummarizeRequestDto;
import com.example.ai_text_summarizer_backend.dto.SummarizeResponseDto;
import com.example.ai_text_summarizer_backend.entity.Summary;
import com.example.ai_text_summarizer_backend.repository.SummaryRepository;
import com.example.ai_text_summarizer_backend.service.SummarizeService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class SummarizeServiceImpl implements SummarizeService {

    private final SummaryRepository summaryRepository;

    @Value("${huggingface.api.key}")
    private String apiKey;

    @Value("${huggingface.api.url}")
    private String apiUrl;

    public SummarizeServiceImpl(SummaryRepository summaryRepository) {
        this.summaryRepository = summaryRepository;
    }

    @Override
    public SummarizeResponseDto summarizeText(SummarizeRequestDto requestDto) {

        String summaryText = callHuggingFace(requestDto.getText());

        Summary summary = new Summary();
        summary.setOriginalText(requestDto.getText());
        summary.setSummarizedText(summaryText);

        Summary saved = summaryRepository.save(summary);

        SummarizeResponseDto response = new SummarizeResponseDto();
        response.setId(saved.getId());
        response.setSummary(saved.getSummarizedText());

        return response;
    }

    // 🔹 Hugging Face API call
    private String callHuggingFace(String text) {
        try {
            String url = "https://router.huggingface.co/hf-inference/models/facebook/bart-large-cnn";

            String requestBody = """
        {
          "inputs": "%s"
        }
        """.formatted(text.replace("\"", "\\\""));

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            // 🔥 THIS IS THE KEY FIX
            headers.setAccept(List.of(MediaType.APPLICATION_JSON));
            headers.setBearerAuth(apiKey);

            RestTemplate restTemplate = new RestTemplate();

            HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

            ResponseEntity<String> response =
                    restTemplate.postForEntity(url, entity, String.class);

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response.getBody());

            return root.get(0).path("summary_text").asText();

        } catch (Exception e) {
            e.printStackTrace();
            return "Error generating summary";
        }
    }


}

