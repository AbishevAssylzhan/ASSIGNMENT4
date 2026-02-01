package kz.asik.library.repository;

import kz.asik.library.entity.LibraryUserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibraryUserRepository extends JpaRepository<LibraryUserEntity, Integer> {
}
