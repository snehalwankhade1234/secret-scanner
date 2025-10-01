package com.secretscanner.service;
import org.springframework.stereotype.Service;

import com.secretscanner.config.SlackConfig;
import com.slack.api.Slack;
import com.slack.api.methods.response.conversations.ConversationsHistoryResponse;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SlackService {
    private final SlackConfig slackConfig;

    public SlackService(SlackConfig slackConfig) {
        this.slackConfig = slackConfig;
    }

    public List<String> fetchMessagesLast24Hours() throws Exception {
        Slack slack = Slack.getInstance();

        Instant yesterday = Instant.now().minusSeconds(24 * 3600);

        ConversationsHistoryResponse history = slack.methods(slackConfig.getBotToken())
                .conversationsHistory(req -> req
                        .channel(slackConfig.getChannelId())
                        .oldest(String.valueOf(yesterday.getEpochSecond()))
                );

        return history.getMessages().stream()
                .map(msg -> msg.getText())
                .collect(Collectors.toList());
    }
}
