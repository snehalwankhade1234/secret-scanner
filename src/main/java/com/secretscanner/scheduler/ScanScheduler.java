package com.secretscanner.scheduler;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.secretscanner.service.ReportService;
import com.secretscanner.service.SecretScannerService;
import com.secretscanner.service.SlackService;

@Component
public class ScanScheduler {

    private final SlackService slackService;
    private final SecretScannerService secretScannerService;
    private final ReportService reportService;

    public ScanScheduler(SlackService slackService,
                         SecretScannerService secretScannerService,
                         ReportService reportService) {
        this.slackService = slackService;
        this.secretScannerService = secretScannerService;
        this.reportService = reportService;
    }

    // Runs once every 24 hours
    @Scheduled(fixedRate = 86400000)
    public void runScan() {
        try {
            var messages = slackService.fetchMessagesLast24Hours();
            var report = reportService.buildReport(messages, secretScannerService);
            reportService.postReport(report);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
