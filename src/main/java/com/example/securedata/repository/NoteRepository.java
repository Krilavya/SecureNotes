package com.example.securedata.repository;

import com.example.securedata.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findAllByOwnerIdOrderByCreatedAtDesc(Long ownerId);
    Optional<Note> findByIdAndOwnerId(Long id, Long ownerId);
}
