package com.namanrai.jobtracker.controller;

import com.namanrai.jobtracker.dto.*;
import com.namanrai.jobtracker.entity.ApplicationStatus;
import com.namanrai.jobtracker.service.*;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import static org.mockito.Mockito. * ;
import static org.junit.jupiter.api.Assertions. * ;
import org.springframework.data.domain.*;

class ApplicationControllerTest {
    @Test void controllerCanBeCreated() {
        ApplicationService s = mock(ApplicationService.class);
        AiAnalysisService ai = mock(AiAnalysisService.class);
        ApplicationController c = new ApplicationController(s, ai);
        when(s.search(any(), any(), any(), eq(0), eq(10))).thenReturn(Page.empty());
        assertNotNull(c);
        assertEquals(0, c.search(null, null, null, 0, 10).getTotalElements());
    }
}
