package kz.asik.library.repository;

import kz.asik.library.entity.LibraryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibraryRepository extends JpaRepository<LibraryEntity, Integer> {
}
