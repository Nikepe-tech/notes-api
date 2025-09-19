package pl.mkryvenia.notes.dto;

import java.time.Instant;

public class NoteResponse {
    private Long id;
    private String title;
    private String content;
    private Instant createdAt;

    public NoteResponse() {}
    public NoteResponse(Long id, String title, String content, Instant createdAt) {
        this.id = id; this.title = title; this.content = content; this.createdAt = createdAt;
    }

    public Long getId() { return  id; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public Instant getCreatedAt() { return createdAt; }
}
