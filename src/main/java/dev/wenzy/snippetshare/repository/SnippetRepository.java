package dev.wenzy.snippetshare.repository;

import dev.wenzy.snippetshare.model.Snippet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SnippetRepository extends JpaRepository<Snippet, Long> {

    Optional<Snippet> findByShortCode(String shortCode);

    boolean existsByShortCode(String shortCode);
}
