package com.secretscanner.service;
import org.springframework.stereotype.Service;

import java.util.regex.Pattern;

@Service
public class SecretScannerService {
    private final Pattern emailPattern = Pattern.compile("\\b[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Z]{2,}\\b", Pattern.CASE_INSENSITIVE);
    private final Pattern apiKeyPattern = Pattern.compile("(?i)(api[_-]?key|secret)[=:][A-Za-z0-9\\-]{10,}");

    public boolean isViolation(String message) {
        return emailPattern.matcher(message).find() || apiKeyPattern.matcher(message).find();
    }
}
