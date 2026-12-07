package com.platinumbench.integration;

import org.apache.tomcat.util.http.parser.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc 
public class ModelIntegrationTest {

@Autowired 
private MockMvc mockMvc;
    
@Test 
public void createModel_validRequest_savesToDatabase(){
    mockMvc.perform(post("/api/models")
            .contentType(MediaType.APPLICATION_JSON)
            .content("""
                {"name": "Phi-4", "family": "Phi", "parameterB" : 14.7}
                """)
        .andExpect(status().isCreated())
        )
}
}
