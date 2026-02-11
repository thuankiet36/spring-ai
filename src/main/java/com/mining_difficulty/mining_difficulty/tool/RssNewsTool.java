package com.mining_difficulty.mining_difficulty.tool;

import com.mining_difficulty.mining_difficulty.dto.NewsItemDto;
import org.springframework.stereotype.Component;

import javax.xml.parsers.DocumentBuilderFactory;
import java.net.URL;
import java.util.List;
import java.util.ArrayList;

@Component
public class RssNewsTool {

    private static final String RSS = "https://cointelegraph.com/rss";

    public List<NewsItemDto> fetchLatest(int limit) {
        List<NewsItemDto> result = new ArrayList<>();
        try {
            var doc = DocumentBuilderFactory.newInstance()
                    .newDocumentBuilder()
                    .parse(new URL(RSS).openStream());

            var nodes = doc.getElementsByTagName("title");

            for (int i = 1; i <= limit; i++) {
                result.add(new NewsItemDto(
                        nodes.item(i).getTextContent()
                ));
            }
        } catch (Exception e) {
            throw new RuntimeException("RSS fetch failed", e);
        }
        return  result;
    }
}
