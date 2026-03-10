package game.network;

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

}