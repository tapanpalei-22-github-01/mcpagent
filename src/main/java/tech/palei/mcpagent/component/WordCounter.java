package tech.palei.mcpagent.component;

import org.springframework.stereotype.Component;

@Component
public class WordCounter {
    public int countWords(String text) {
        if (text == null || text.isEmpty())
            return 0;
        return text.trim().split("\\s+").length;
    }
}
