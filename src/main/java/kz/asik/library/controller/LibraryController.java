package kz.asik.library.controller;

import kz.asik.library.entity.LibraryEntity;
import kz.asik.library.repository.LibraryRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libraries")
public class LibraryController {

    private final LibraryRepository repo;

    public LibraryController(LibraryRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<LibraryEntity> all() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public LibraryEntity one(@PathVariable Integer id) {
        return repo.findById(id).orElseThrow();
    }

    @PostMapping
    public LibraryEntity create(@RequestBody LibraryEntity library) {
        library.setId(null);
        return repo.save(library);
    }

    @PutMapping("/{id}")
    public LibraryEntity update(@PathVariable Integer id,
                                @RequestBody LibraryEntity library) {

        LibraryEntity existing = repo.findById(id).orElseThrow();
        existing.setName(library.getName());
        existing.setAddress(library.getAddress());
        return repo.save(existing);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        repo.deleteById(id);
    }
}
