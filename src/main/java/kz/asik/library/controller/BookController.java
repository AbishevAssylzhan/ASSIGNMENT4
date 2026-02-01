package kz.asik.library.controller;

import kz.asik.library.dto.BookRequest;
import kz.asik.library.entity.BookEntity;
import kz.asik.library.repository.BookRepository;
import kz.asik.library.repository.LibraryRepository;
import kz.asik.library.repository.LibraryUserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookRepository bookRepo;
    private final LibraryRepository libraryRepo;
    private final LibraryUserRepository userRepo;

    public BookController(BookRepository bookRepo,
                          LibraryRepository libraryRepo,
                          LibraryUserRepository userRepo) {
        this.bookRepo = bookRepo;
        this.libraryRepo = libraryRepo;
        this.userRepo = userRepo;
    }

    @GetMapping
    public List<BookEntity> all() {
        return bookRepo.findAll();
    }

    @GetMapping("/{id}")
    public BookEntity one(@PathVariable Integer id) {
        return bookRepo.findById(id).orElseThrow();
    }

    @PostMapping
    public BookEntity create(@RequestBody BookRequest req) {
        BookEntity b = new BookEntity();
        b.setName(req.name);
        b.setAuthor(req.author);
        b.setYear(req.year);
        b.setPages(req.pages);

        if (req.libraryId != null)
            b.setLibrary(libraryRepo.findById(req.libraryId).orElseThrow());

        if (req.userId != null)
            b.setUser(userRepo.findById(req.userId).orElseThrow());

        return bookRepo.save(b);
    }

    @PutMapping("/{id}")
    public BookEntity update(@PathVariable Integer id,
                             @RequestBody BookRequest req) {

        BookEntity b = bookRepo.findById(id).orElseThrow();

        b.setName(req.name);
        b.setAuthor(req.author);
        b.setYear(req.year);
        b.setPages(req.pages);

        b.setLibrary(req.libraryId == null ? null :
                libraryRepo.findById(req.libraryId).orElseThrow());

        b.setUser(req.userId == null ? null :
                userRepo.findById(req.userId).orElseThrow());

        return bookRepo.save(b);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        bookRepo.deleteById(id);
    }
}
