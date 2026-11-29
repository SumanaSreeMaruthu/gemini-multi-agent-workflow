package dev.sumana.portfolio.repository;
import java.util.List;
import dev.sumana.portfolio.entity.WorkflowStep;
import org.springframework.data.jpa.repository.JpaRepository;
public interface WorkflowStepRepository extends JpaRepository<WorkflowStep,Long> {
 List<WorkflowStep> findByWorkflowIdOrderByCreatedAtDesc(Long workflowId);
}