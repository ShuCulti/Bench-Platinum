package com.platinumbench.integration;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class ModelIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void createModel_validRequest_savesToDatabase() throws Exception {
        mockMvc.perform(post("/api/models")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                 { "name": "IT-Model2", "family": "Integration", "parameterB": 1.5 }
                                """)).andExpect(status().isCreated())
                                .andExpect(jsonPath("$.name").value("IT-Model2"))
                                .andExpect(jsonPath("$.id").exists());
    }

    @Test
    public void createThenGetModel_roundTrip_returnsSaveModel() throws Exception {

        MvcResult result = mockMvc.perform(post("/api/models")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                { "name": "IT-Model", "family": "Integration", "parameterB": 1.5 }
                                """)).andExpect(status().isCreated())
                        .andReturn();

        String location = result.getResponse().getHeader("Location");

        mockMvc.perform(get(location)
                    .contentType(MediaType.APPLICATION_JSON)
                ).andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("IT-Model"))
                .andExpect(jsonPath("$.id").exists());

    }

    @Test 
    public void updateModel_existingModel_saveChanges() throws Exception{
        MvcResult mvcResult = mockMvc.perform(post("/api/models")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                            { "name": "IT-Update", "family": "Integration", "parameterB": 1.5 }
                            """))
                    .andExpect(status().isCreated())
                    .andReturn();
        
        String location = mvcResult.getResponse().getHeader("Location");

        mockMvc.perform(put(location)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                            { "name": "IT-Update", "family": "Integration", "parameterB": 2.5 }
                            """))
                    .andExpect(status().isOk());

        mockMvc.perform(get(location))
                        .andExpect(status().isOk())
                        .andExpect(jsonPath("$.parameterB").value(2.5))
                        .andExpect(jsonPath("$.id").exists());
        }


    @Test
    public void deleteModel_existingModel_isGone() throws Exception{
        MvcResult mvcResult = mockMvc.perform(post("/api/models")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                            { "name": "IT-Delete", "family": "Integration", "parameterB": 1.5 }
                            """))
                    .andExpect(status().isCreated())
                    .andReturn();

        String location = mvcResult.getResponse().getHeader("Location");

        mockMvc.perform(delete(location))
                    .andExpect(status().isNoContent());

        mockMvc.perform(get(location))
                    .andExpect(status().isNotFound());
    }
    
}
