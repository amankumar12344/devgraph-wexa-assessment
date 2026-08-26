package com.wexaai.devgraph.service;

import com.wexaai.devgraph.dto.TechnologyDto;
import com.wexaai.devgraph.repository.TechnologyRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TechnologyService {

    private static final Logger log = LoggerFactory.getLogger(TechnologyService.class);
    private final TechnologyRepository technologyRepository;

    public TechnologyService(TechnologyRepository technologyRepository) {
        this.technologyRepository = technologyRepository;
    }

    public List<TechnologyDto> getAllTechnologies() {
        return technologyRepository.findAll();
    }
}
