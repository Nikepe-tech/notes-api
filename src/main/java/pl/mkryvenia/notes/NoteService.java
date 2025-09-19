package pl.mkryvenia.notes;

import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class NoteService {

    private final NoteRepository repo;

    public NoteService(NoteRepository repo) {
        this.repo = repo;
    }

    public List<Note> findAll() {
        return repo.findAll();
    }
    public Page<Note> findAll(Pageable pageable) {
        return repo.findAll(pageable);
    }

    public Note findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found: " + id));
    }

    public Note create(Note n) {
        return repo.save(n);
    }

    public Note update(Long id, Note payload) {
        Note n = findById(id);
        n.setTitle(payload.getTitle());
        n.setContent(payload.getContent());
        return repo.save(n);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
