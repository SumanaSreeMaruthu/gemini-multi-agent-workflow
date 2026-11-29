package dev.sumana.portfolio.entity;
import jakarta.persistence.*;
import java.time.Instant;
@Entity
@Table(name="workflow_steps")
public class WorkflowStep {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private Long workflowId;
 @Column(nullable=false,length=2000) private String instruction;
 @Column(nullable=false,length=32) private String status;
 @Column(nullable=false) private Instant createdAt;
 protected WorkflowStep(){}
 public WorkflowStep(Long workflowId,String instruction){this.workflowId=workflowId;this.instruction=instruction;this.status="OPEN";this.createdAt=Instant.now();}
 public Long getId(){return id;}
 public Long getWorkflowId(){return workflowId;}
 public String getInstruction(){return instruction;}
 public String getStatus(){return status;}
 public Instant getCreatedAt(){return createdAt;}
 public void resolve(){this.status="RESOLVED";}
}