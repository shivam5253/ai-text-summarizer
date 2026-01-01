package com.example.ai_text_summarizer_backend.repository;

import com.example.ai_text_summarizer_backend.entity.Summary;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SummaryRepository extends JpaRepository<Summary,Long> {

}
