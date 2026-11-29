package dev.sumana.portfolio.test;
import dev.sumana.portfolio.entity.WorkflowStep;
import dev.sumana.portfolio.repository.WorkflowStepRepository;
import dev.sumana.portfolio.service.WorkflowStepService;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;
@ExtendWith(MockitoExtension.class)
class WorkflowStepServiceTest {
 @Mock WorkflowStepRepository repository;
 @InjectMocks WorkflowStepService service;
 @Test void listsRecordsForOwner(){
  when(repository.findByWorkflowIdOrderByCreatedAtDesc(1L)).thenReturn(List.of());
  assertTrue(service.list(1L).isEmpty());
 }
 @Test void rejectsBlankDescription(){
  assertThrows(ResponseStatusException.class,()->service.create(1L," "));
  verifyNoInteractions(repository);
 }
 @Test void rejectsInvalidOwner(){
  assertThrows(ResponseStatusException.class,()->service.list(-1L));
 }
 @Test void rejectsUnknownRecord(){
  assertThrows(ResponseStatusException.class,()->service.resolve(999L));
 }
}