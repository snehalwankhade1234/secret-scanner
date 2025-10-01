package com.secretscanner.model;

import lombok.Data;

@Data
public class ViolationReport {
    private int totalMessages;
    private int violationsFound;
    private String summary;
}
