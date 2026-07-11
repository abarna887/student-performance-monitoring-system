package com.student.Spms.models;

import java.util.List;

// Gemini API-ku namma anuppura data structure
public record GeminiRequest(List<Content> contents) {
    public record Content(List<Part> parts) {}
    public record Part(String text) {}
}
