package network;

import java.util.ArrayList;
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

    public static Message parse(String raw) {
        String[] words = raw.trim().split("\\s+");
        if (words.length < 2) return null;
        List<String> params = new ArrayList<>();
        for (int i = 2; i < words.length; i++) {
            params.add(words[i]);
        }
        return new Message(words[0], words[1], params);
    }

    public String getParam(int i) {
        return i < params.size() ? params.get(i) : null;
    }

    @Override
    public String toString() {
        return source + " " + keyword + " " + String.join(" ", params);
    }
}