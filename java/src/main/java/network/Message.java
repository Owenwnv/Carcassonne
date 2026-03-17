package network;

import java.util.Arrays;
import java.util.List;

public class Message {

    private final String source;
    private final String keyword;
    private final List<String> params;

    public Message(String source, String keyword, List<String> params) {
        this.source = source;
        this.keyword = keyword;
        this.params = params;
    }

    public String getSource() {
        return source;
    }

    public String getKeyword() {
        return keyword;
    }

    public List<String> getParams() {
        return params;
    }
    // penser a gerer le rang pour les blames
    public static Message parse(String raw) {
        String[] words = raw.trim().split("\\s+");
        if (words.length < 2) return null;
        return new Message(
                words[0],
                words[1],
                Arrays.asList(words).subList(2, words.length)
        );
    }
    public String getParam(int i) {
        return i < params.size() ? params.get(i) : null;
    }
    @Override
    public String toString() {
        return source + " " + keyword + " " + String.join(" ", params);
    }
}