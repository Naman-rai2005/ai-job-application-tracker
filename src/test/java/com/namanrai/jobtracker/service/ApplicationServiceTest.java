package com.namanrai.jobtracker.service;

import com.namanrai.jobtracker.entity.*;
import com.namanrai.jobtracker.repository.ApplicationRepository;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import static org.junit.jupiter.api.Assertions. * ;
import static org.mockito.Mockito. * ;
import java.util.*;

class ApplicationServiceTest {
    @Mock ApplicationRepository repo;
    @Mock CompanyService companies;
    @Mock ContactService contacts;
    @InjectMocks ApplicationService service;
    ApplicationServiceTest() {
        MockitoAnnotations.openMocks(this);
    }
    @Test void getMissingApplicationThrows() {
        when(repo.findById(99L)).thenReturn(Optional.empty());
        assertThrows(com.namanrai.jobtracker.exception.ResourceNotFoundException.class, () -> service.find(99L));
    }
    @Test void saveAiResultPersistsAnalysis() {
        Application a = new Application();
        a.setId(1L);
        when(repo.findById(1L)).thenReturn(Optional.of(a));
        var x = new com.namanrai.jobtracker.dto.AiAnalysisResponse(84,
             List.of("Java", "Spring Boot"), List.of("Kafka"));
        service.saveAiResult(1L, x);
        assertEquals(84, a.getMatchScore());
        assertEquals("Java, Spring Boot", a.getMatchingSkills());
        assertEquals("Kafka", a.getMissingSkills());
        verify(repo).save(a);
    }
}
