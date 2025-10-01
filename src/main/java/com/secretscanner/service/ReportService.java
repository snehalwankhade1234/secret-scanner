package com.secretscanner.service;
import org.springframework.stereotype.Service;

import com.secretscanner.config.SlackConfig;
import com.secretscanner.model.ViolationReport;
import com.slack.api.Slack;

import java.util.List;

@Service
public class ReportService {
    private final SlackConfig slackConfig;

    public ReportService(SlackConfig slackConfig) {
        this.slackConfig = slackConfig;
    }

    public ViolationReport buildReport(List<String> messages, SecretScannerService scanner) {
        ViolationReport report = new ViolationReport();
        report.setTotalMessages(messages.size());

        int violations = (int) messages.stream()
                .filter(scanner::isViolation)
                .count();

        report.setViolationsFound(violations);
        report.setSummary("Scanned " + report.getTotalMessages() +
                " messages in the last 24h. Found " + violations + " DLC violations.");

        return report;
    }

    public void postReport(ViolationReport report) throws Exception {
        Slack slack = Slack.getInstance();
        slack.methods(slackConfig.getBotToken())
                .chatPostMessage(req -> req
                        .channel(slackConfig.getChannelId())
                        .text(report.getSummary())
                );
    }
}
