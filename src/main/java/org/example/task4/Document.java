package org.example.task4;

public class Document {

    private final String title;
    private final String content;

    public Document(String title, String content) {
        this.title   = title;
        this.content = content;
    }

    public String getTitle()   { return title; }
    public String getContent() { return content; }

    @Override
    public String toString() {
        int preview = Math.min(content.length(), 60);
        return String.format("Document{title='%s', content='%s...'}", title, content.substring(0, preview));
    }
}
