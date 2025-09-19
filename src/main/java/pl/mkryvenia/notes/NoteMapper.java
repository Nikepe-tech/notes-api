package pl.mkryvenia.notes;

import pl.mkryvenia.notes.dto.NoteRequest;
import pl.mkryvenia.notes.dto.NoteResponse;

import java.time.Instant;

public class NoteMapper {

    public static Note toEntity(NoteRequest req) {
        if (req == null) return null;
        return new Note(
                null,
                req.getTitle(),
                req.getContent(),
                null
        );
    }

    public static NoteResponse toDto(Note entity) {
        if (entity == null) return null;

        Instant createdAtInstant = entity.getCreatedAt() != null
                ? entity.getCreatedAt().toInstant()
                : null;

        return new NoteResponse(
                entity.getId(),
                entity.getTitle(),
                entity.getContent(),
                createdAtInstant
        );
    }
}

