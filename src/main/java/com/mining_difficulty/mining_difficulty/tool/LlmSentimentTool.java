package com.mining_difficulty.mining_difficulty.tool;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mining_difficulty.mining_difficulty.domain.NewsSentimentLevel;
import com.mining_difficulty.mining_difficulty.dto.SentimentResultDto;
import org.springframework.ai.chat.ChatClient;
import org.springframework.ai.chat.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class LlmSentimentTool {
    private final ChatClient chatClient;
    private final ObjectMapper objectMapper;

    public LlmSentimentTool(ChatClient chatClient, ObjectMapper objectMapper) {
        this.chatClient = chatClient;
        this.objectMapper = objectMapper;
    }

    public SentimentResultDto analyze(String title) {
        String template = """
        You are a professional crypto market analyst.

        Analyze sentiment of the following crypto news title.

        Respond ONLY in valid JSON:
        {
          "sentiment": "POSITIVE | NEUTRAL | NEGATIVE",
          "confidence": 0.0-1.0,
          "reason": "short explanation"
        }

        Title: {title}
        """;

        PromptTemplate promptTemplate = new PromptTemplate(
                template,
                Map.of("title", title)
        );

        Prompt prompt = promptTemplate.create();
        ChatResponse chatResponse = chatClient.call(prompt);
        String content = chatResponse
                .getResult()
                .getOutput()
                .getContent();
        return parse(content);
    }

    private SentimentResultDto parse(String json) {
        try {
            JsonNode node = objectMapper.readTree(json);
            return new SentimentResultDto(
                    NewsSentimentLevel.valueOf(node.get("sentiment").asText()),
                    node.get("confidence").asDouble(),
                    node.get("reason").asText()
            );
        } catch (Exception e) {
            return new SentimentResultDto(
                    NewsSentimentLevel.NEUTRAL,
                    0.5,
                    "Fallback sentiment"
            );
        }
    }
}
