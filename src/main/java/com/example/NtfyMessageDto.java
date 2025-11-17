package com.example;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

public record NtfyMessageDto(

        long time,
        String event,
        String topic,
        String message
) {
    public LocalDateTime getLocalTime() {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(time * 1000), ZoneId.systemDefault());
    }
}