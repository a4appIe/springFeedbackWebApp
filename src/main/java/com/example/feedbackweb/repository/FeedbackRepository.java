package com.example.feedbackweb.repository;

import com.example.feedbackweb.model.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {}
