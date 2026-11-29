package dev.sumana.portfolio.repository;

import java.util.List;
import dev.sumana.portfolio.entity.RecordNote;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecordNoteRepository extends JpaRepository<RecordNote, Long> {
    List<RecordNote> findByResourceTypeAndResourceIdOrderByCreatedAtDesc(
            String resourceType, Long resourceId);
}
