package pl.mkryvenia.notes;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pl.mkryvenia.notes.dto.NoteRequest;
import pl.mkryvenia.notes.dto.NoteResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.GetMapping;

import pl.mkryvenia.notes.dto.PageResponse;

import static pl.mkryvenia.notes.NoteMapper.*;

@Tag(name = "Notes")
@RestController
@RequestMapping("/api/notes")
public class NoteController {

    private final NoteService service;

    public NoteController(NoteService service) {
        this.service = service;
    }

    @Operation(summary = "List notes (paged)")
    @GetMapping
    public PageResponse<NoteResponse> listPaged(
            @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable,
            @RequestParam(required = false) String q
    ) {
        Pageable safe = (pageable == null)
                ? PageRequest.of(0, 10, Sort.by("createdAt").descending())
                :pageable;

        var page = service.findAll(safe);
        return PageMapper.map(page, NoteMapper::toDto);
    }

    @Operation(summary = "Get note by id")
    @ApiResponse(responseCode = "404", description = "Note not found")
    @GetMapping("/{id}")
    public NoteResponse one(@PathVariable Long id) {
        return toDto(service.findById(id));
    }

    @Operation(summary = "Created note")
    @ApiResponse(responseCode = "201", description = "Created")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public NoteResponse create(@Valid @RequestBody NoteRequest req) {
        return toDto(service.create(toEntity(req)));
    }

    @Operation(summary = "Update note")
    @PutMapping("/{id}")
    public NoteResponse update(@PathVariable Long id, @Valid @RequestBody NoteRequest req) {
        return toDto(service.update(id, toEntity(req)));
    }

    @Operation(summary = "Delete note")
    @ApiResponse(responseCode = "204", description = "No content")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}