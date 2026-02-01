package kz.asik.library.controller;

import kz.asik.library.entity.LibraryUserEntity;
import kz.asik.library.repository.LibraryUserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class LibraryUserController {

    private final LibraryUserRepository repo;

    public LibraryUserController(LibraryUserRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<LibraryUserEntity> all() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public LibraryUserEntity one(@PathVariable Integer id) {
        return repo.findById(id).orElseThrow();
    }

    @PostMapping
    public LibraryUserEntity create(@RequestBody LibraryUserEntity user) {
        user.setId(null);
        return repo.save(user);
    }

    @PutMapping("/{id}")
    public LibraryUserEntity update(@PathVariable Integer id,
                                    @RequestBody LibraryUserEntity user) {

        LibraryUserEntity existing = repo.findById(id).orElseThrow();
        existing.setUsername(user.getUsername());
        return repo.save(existing);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        repo.deleteById(id);
    }
}
