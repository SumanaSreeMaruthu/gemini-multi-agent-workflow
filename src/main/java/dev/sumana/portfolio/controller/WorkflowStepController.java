package dev.sumana.portfolio.controller;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;
import dev.sumana.portfolio.entity.WorkflowStep;
import dev.sumana.portfolio.service.WorkflowStepService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/v1/workflow-steps")
public class WorkflowStepController {
 public record CreateRequest(@NotBlank @Size(max=2000) String instruction){}
 private final WorkflowStepService service;
 public WorkflowStepController(WorkflowStepService service){this.service=service;}
 @GetMapping("/owner/{workflowId}")
 public List<WorkflowStep> list(@PathVariable Long workflowId){return service.list(workflowId);}
 @PostMapping("/owner/{workflowId}")
 @ResponseStatus(HttpStatus.CREATED)
 public WorkflowStep create(@PathVariable Long workflowId,@Valid @RequestBody CreateRequest request){return service.create(workflowId,request.instruction());}
 @PatchMapping("/{id}/resolve")
 public WorkflowStep resolve(@PathVariable Long id){return service.resolve(id);}
}