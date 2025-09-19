package pl.mkryvenia.notes.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class NoteRequest {
    @NotBlank
    @Size(max = 255)
    private String title;

    @Size(max = 4000)
    private String content;

    public NoteRequest() {}
    public NoteRequest(String title, String content) {
        this.title = title; this.content = content;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
