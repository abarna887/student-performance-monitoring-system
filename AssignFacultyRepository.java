package com.student.Spms.models;

import java.util.List;

// Gemini API thiruppi tharara data structure
public record GeminiResponse(List<Candidate> candidates) {
    public record Candidate(Content content) {}
    public record Content(List<Part> parts) {}
    public record Part(String text) {}
}