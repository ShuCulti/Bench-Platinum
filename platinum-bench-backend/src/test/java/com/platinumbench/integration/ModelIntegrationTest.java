package com.platinumbench.integration;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.springframework.http.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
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
                                                """)).andExpect(status().isCreated());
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

        }

}
