package com.wexaai.devgraph;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.wexaai.devgraph.controller.DeveloperController;
import com.wexaai.devgraph.dto.DeveloperDto;
import com.wexaai.devgraph.exception.GlobalExceptionHandler;
import com.wexaai.devgraph.exception.ResourceNotFoundException;
import com.wexaai.devgraph.service.DeveloperService;
import com.wexaai.devgraph.service.GraphService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(DeveloperController.class)
@Import(GlobalExceptionHandler.class)
class DeveloperControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DeveloperService developerService;

    @MockBean
    private GraphService graphService;

    @Test
    void GET_developers_returns200WithList() throws Exception {
        when(developerService.getAllDevelopers()).thenReturn(List.of(
                DeveloperDto.builder().id("dev-001").name("Aman Kumar").build()));

        mockMvc.perform(get("/api/developers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value("dev-001"))
                .andExpect(jsonPath("$[0].name").value("Aman Kumar"));
    }

    @Test
    void GET_developer_notFound_returns404WithFriendlyMessage() throws Exception {
        when(developerService.getDeveloperById("nonexistent"))
                .thenThrow(new ResourceNotFoundException("Developer", "nonexistent"));

        mockMvc.perform(get("/api/developers/nonexistent"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").exists())
                // IMPORTANT: no stack trace in response
                .andExpect(jsonPath("$.exception").doesNotExist());
    }

    @Test
    void GET_developers_withSearchQuery_delegatesToSearch() throws Exception {
        when(developerService.searchDevelopers("Aman")).thenReturn(List.of(
                DeveloperDto.builder().id("dev-001").name("Aman Kumar").build()));

        mockMvc.perform(get("/api/developers").param("query", "Aman"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Aman Kumar"));
    }

    @Test
    void GET_developers_withSkillFilter_delegatesToFilterBySkill() throws Exception {
        when(developerService.filterBySkill("Java")).thenReturn(List.of(
                DeveloperDto.builder().id("dev-001").name("Aman Kumar").build()));

        mockMvc.perform(get("/api/developers").param("skill", "Java"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }
}
