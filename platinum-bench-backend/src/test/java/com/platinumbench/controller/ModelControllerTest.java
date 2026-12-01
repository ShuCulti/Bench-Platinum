package com.platinumbench.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.platinumbench.logic.ModelService;

@ExtendWith(MockitoExtension.class)
public class ModelControllerTest {

    @Mock 
    ModelService modelService;
    
    private MockMvc mockMvc;

    @BeforeEach 
    void setup(){
        mockMvc = MockMvcBuilders.standaloneSetup(new ModelController(modelService))
            .setControllerAdvice(new GEH())
            .build();
    }
}
