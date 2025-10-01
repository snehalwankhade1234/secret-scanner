package com.secretscanner.config;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SlackConfig {
    @Value("${slack.bot.token}")
    private String botToken;

    @Value("${slack.channel.id}")
    private String channelId;

    public String getBotToken() {
        return botToken;
    }

    public String getChannelId() {
        return channelId;
    }
}
