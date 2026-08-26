package com.wexaai.devgraph;

import com.wexaai.devgraph.dto.DeveloperDto;
import com.wexaai.devgraph.dto.DeveloperProfileDto;
import com.wexaai.devgraph.dto.SimilarDeveloperDto;
import com.wexaai.devgraph.exception.ResourceNotFoundException;
import com.wexaai.devgraph.repository.DeveloperRepository;
import com.wexaai.devgraph.service.DeveloperService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeveloperServiceTest {

    @Mock
    private DeveloperRepository developerRepository;

    @InjectMocks
    private DeveloperService developerService;

    private DeveloperDto sampleDev;
    private DeveloperProfileDto sampleProfile;

    @BeforeEach
    void setUp() {
        sampleDev = DeveloperDto.builder()
                .id("dev-001")
                .name("Aman Kumar")
                .title("Senior Backend Engineer")
                .experienceYears(6)
                .location("Bangalore")
                .build();

        sampleProfile = DeveloperProfileDto.builder()
                .developer(sampleDev)
                .skills(List.of(
                        DeveloperProfileDto.SkillWithProficiencyDto.builder()
                                .name("Java").proficiency(9).build()))
                .projects(List.of())
                .companies(List.of())
                .skillCount(1)
                .projectCount(0)
                .companyCount(0)
                .build();
    }

    // ── getAllDevelopers ───────────────────────────────────────

    @Test
    void getAllDevelopers_returnsList() {
        when(developerRepository.findAll()).thenReturn(List.of(sampleDev));

        List<DeveloperDto> result = developerService.getAllDevelopers();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Aman Kumar");
        verify(developerRepository).findAll();
    }

    // ── searchDevelopers ───────────────────────────────────────

    @Test
    void searchDevelopers_withBlankQuery_returnsAll() {
        when(developerRepository.findAll()).thenReturn(List.of(sampleDev));

        List<DeveloperDto> result = developerService.searchDevelopers("   ");

        assertThat(result).hasSize(1);
        verify(developerRepository).findAll();
        verify(developerRepository, never()).search(any());
    }

    @Test
    void searchDevelopers_withQuery_delegatesToRepository() {
        when(developerRepository.search("Aman")).thenReturn(List.of(sampleDev));

        List<DeveloperDto> result = developerService.searchDevelopers("Aman");

        assertThat(result).hasSize(1);
        verify(developerRepository).search("Aman");
    }

    // ── getDeveloperById ───────────────────────────────────────

    @Test
    void getDeveloperById_found_returnsDto() {
        when(developerRepository.findById("dev-001")).thenReturn(Optional.of(sampleDev));

        DeveloperDto result = developerService.getDeveloperById("dev-001");

        assertThat(result.getId()).isEqualTo("dev-001");
    }

    @Test
    void getDeveloperById_notFound_throwsResourceNotFoundException() {
        when(developerRepository.findById("nonexistent")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> developerService.getDeveloperById("nonexistent"))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Developer");
    }

    // ── getFullProfile ─────────────────────────────────────────

    @Test
    void getFullProfile_enrichesWithDiscoveredSkills() {
        when(developerRepository.findFullProfile("dev-001")).thenReturn(Optional.of(sampleProfile));
        when(developerRepository.findDiscoveredSkills("dev-001")).thenReturn(
                List.of(DeveloperProfileDto.DiscoveredSkillDto.builder()
                        .skillName("Machine Learning").discoveredViaProject("SentinelML Fraud").build()));

        DeveloperProfileDto result = developerService.getFullProfile("dev-001");

        assertThat(result.getDiscoveredSkills()).hasSize(1);
        assertThat(result.getDiscoveredSkills().get(0).getSkillName()).isEqualTo("Machine Learning");
    }

    // ── getSimilarDevelopers ───────────────────────────────────

    @Test
    void getSimilarDevelopers_filtersZeroScoreCandidates() {
        when(developerRepository.findById("dev-001")).thenReturn(Optional.of(sampleDev));

        SimilarDeveloperDto highScore = SimilarDeveloperDto.builder()
                .developer(DeveloperDto.builder().id("dev-002").name("Priya Sharma").build())
                .score(5).sharedSkills(2).sharedTechnologies(1).build();

        SimilarDeveloperDto zeroScore = SimilarDeveloperDto.builder()
                .developer(DeveloperDto.builder().id("dev-099").name("Unknown Dev").build())
                .score(0).sharedSkills(0).sharedTechnologies(0).build();

        when(developerRepository.findSimilarDevelopers("dev-001", 10))
                .thenReturn(List.of(highScore, zeroScore));

        List<SimilarDeveloperDto> result = developerService.getSimilarDevelopers("dev-001", 10);

        // Zero-score candidates should be filtered out by business logic in service
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getDeveloper().getName()).isEqualTo("Priya Sharma");
    }
}
