package pl.mkryvenia.notes;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;
import static pl.mkryvenia.notes.Note.note;

public class NoteServiceTest {

    NoteRepository repo = mock(NoteRepository.class);
    NoteService service = new NoteService(repo);

    @Test
    void findAll_returnsList() {
        when(repo.findAll()).thenReturn(List.of(note(null, "A","a"), note(null,"B","b")));
        var out = service.findAll();
        assertThat(out).hasSize(2);
        verify(repo).findAll();
    }

    @Test
    void findById_found() {
        var n = note(null,"A","a");
        when(repo.findById(1L)).thenReturn(Optional.of(n));

        var out = service.findById(1L);
        assertThat(out.getTitle()).isEqualTo("A");
        verify(repo).findById(1L);
    }

    @Test
    void findById_notFound_throws() {
        when(repo.findById(99L)).thenReturn(Optional.empty());

        var ex = assertThrows(RuntimeException.class, () -> service.findById(99L));
        assertThat(ex.getMessage()).startsWith("Note not found");
        verify(repo).findById(99L);
    }

    @Test
    void create_savesEntity() {
        var n = note(null,"A", "a");
        when(repo.save(any())).thenAnswer(inv -> inv.getArgument(0));

        var out = service.create(n);

        var captor = ArgumentCaptor.forClass(Note.class);
        verify(repo).save(captor.capture());
        assertThat(captor.getValue().getTitle()).isEqualTo("A");
        assertThat(out.getTitle()).isEqualTo("A");
    }

    @Test
    void update_copiesFieldsAndSaves() {
        var existed = note(null,"Old","x");
        when(repo.findById(5L)).thenReturn(Optional.of(existed));
        when(repo.save(any())).thenAnswer(inv -> inv.getArgument(0));

        var payload = note(null,"New","y");
        var out = service.update(5L, payload);

        assertThat(out.getTitle()).isEqualTo("New");
        assertThat(out.getContent()).isEqualTo("y");
        verify(repo).save(existed);
    }

    @Test
    void delete_callsRepository() {
        service.delete(7L);
        verify(repo).deleteById(7L);
    }
}
