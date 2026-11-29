package dev.sumana.portfolio.step;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
public interface WorkflowStepRepository extends JpaRepository<WorkflowStep,Long> {
 List<WorkflowStep> findByWorkflowIdOrderByCreatedAtDesc(Long workflowId);
}