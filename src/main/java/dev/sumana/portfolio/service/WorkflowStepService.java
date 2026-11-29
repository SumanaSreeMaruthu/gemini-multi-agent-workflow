package dev.sumana.portfolio.service;
import java.util.List;
import dev.sumana.portfolio.entity.WorkflowStep;
import dev.sumana.portfolio.repository.WorkflowStepRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
@Service
public class WorkflowStepService {
 private final WorkflowStepRepository repository;
 public WorkflowStepService(WorkflowStepRepository repository){this.repository=repository;}
 @Transactional(readOnly=true)
 public List<WorkflowStep> list(Long workflowId){validateId(workflowId);return repository.findByWorkflowIdOrderByCreatedAtDesc(workflowId);}
 @Transactional
 public WorkflowStep create(Long workflowId,String instruction){validateId(workflowId);if(instruction==null||instruction.isBlank()||instruction.length()>2000)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Workflow step text must be 1-2000 characters");return repository.save(new WorkflowStep(workflowId,instruction.trim()));}
 @Transactional
 public WorkflowStep resolve(Long id){validateId(id);WorkflowStep record=repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Workflow step not found"));record.resolve();return repository.save(record);}
 private void validateId(Long id){if(id==null||id<=0)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid identifier");}
}