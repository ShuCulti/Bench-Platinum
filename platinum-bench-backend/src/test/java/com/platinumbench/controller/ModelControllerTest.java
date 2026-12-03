package com.platinumbench.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.platinumbench.domain.Model;
import com.platinumbench.logic.ModelService;
import com.platinumbench.logic.exception.DuplicateModelException;
import com.platinumbench.logic.exception.ModelNotFoundException;

@WebMvcTest(ModelController.class)
public class ModelControllerTest {

    @MockitoBean
    ModelService modelService;

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void getAllModels_returns200WithEveryModel() throws Exception{
        Model phiModel = new Model(
            5L,
            "Phi-4",
            "Phi",
            new BigDecimal("14.7")
        );

        Model gemmaModel = new Model(
            6L,
            "Gemma 4",
            "Gemma",
            new BigDecimal("4.3")
        );

        when(modelService.getAllModels()).thenReturn(List.of(phiModel, gemmaModel));
        mockMvc.perform(get("/api/models"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(2))
            .andExpect(jsonPath("$[0].name").value("Phi-4"))
            .andExpect(jsonPath("$[1].name").value("Gemma 4"));
    }

    @Test
    public void getAllModels_withNameParam_returns200WithMatchingModel() throws Exception{
        Model mockModel = new Model(
            5L,
            "Phi-4",
            "Phi",
            new BigDecimal("14.7")
        );

        when(modelService.getModelByName("Phi-4")).thenReturn(List.of(mockModel));
        mockMvc.perform(get("/api/models?name=Phi-4"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(1))
            .andExpect(jsonPath("$[0].name").value("Phi-4"));
    }

    @Test
    public void getModelById_existingId_returns200WithModel() throws Exception{
        Model mockModel = new Model(
            5L,
            "Phi-4",
            "Phi",
            new BigDecimal("14.7")
        );

        when(modelService.getModelById(5L)).thenReturn(Optional.of(mockModel));
        mockMvc.perform(get("/api/models/5"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("Phi-4"));
    }

    @Test
    public void getModelById_unknownId_returns404() throws Exception{
        when(modelService.getModelById(99L)).thenReturn(Optional.empty());
        mockMvc.perform(get("/api/models/99"))
            .andExpect(status().isNotFound());
    }

    @Test
    public void createModel_validRequest_returns201WithModel() throws Exception{
        Model savedModel = new Model(
            5L,
            "Phi-4",
            "Phi",
            new BigDecimal("14.7")
        );

        when(modelService.createModel(any(Model.class))).thenReturn(savedModel);
        mockMvc.perform(post("/api/models")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    { "name": "Phi-4", "family": "Phi", "parameterB": 14.7 }
                    """))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", "http://localhost/api/models/5"))
            .andExpect(jsonPath("$.id").value(5))
            .andExpect(jsonPath("$.name").value("Phi-4"));
    }

    @Test
    public void createModel_duplicateName_returns409() throws Exception{
        when(modelService.createModel(any(Model.class))).thenThrow(new DuplicateModelException("Phi-4"));
        mockMvc.perform(post("/api/models")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    { "name": "Phi-4", "family": "Phi", "parameterB": 14.7 }
                    """))
            .andExpect(status().isConflict())
            .andExpect(jsonPath("$.detail").value("Model named Phi-4 already exists"));
    }

    @Test
    public void createModel_invalidFields_returns400() throws Exception{
        mockMvc.perform(post("/api/models")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    { "name": "", "family": "", "parameterB": -5 }
                    """))
            .andExpect(status().isBadRequest());

        verifyNoInteractions(modelService);
    }

    @Test
    public void updateModel_existingId_returns200WithUpdatedModel() throws Exception{
        Model updatedModel = new Model(
            5L,
            "Phi-4",
            "Phi",
            new BigDecimal("14.8")
        );

        when(modelService.updateModel(eq(5L), any(Model.class))).thenReturn(updatedModel);
        mockMvc.perform(put("/api/models/5")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    { "name": "Phi-4", "family": "Phi", "parameterB": 14.8 }
                    """))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(5))
            .andExpect(jsonPath("$.parameterB").value(14.8));
    }

    @Test
    public void updateModel_unknownId_returns404() throws Exception{
        when(modelService.updateModel(eq(99L), any(Model.class))).thenThrow(new ModelNotFoundException(99L));
        mockMvc.perform(put("/api/models/99")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    { "name": "Phi-4", "family": "Phi", "parameterB": 14.7 }
                    """))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.detail").value("Model with id 99 not found"));
    }

    @Test
    public void updateModel_nameTakenByOtherModel_returns409() throws Exception{
        when(modelService.updateModel(eq(1L), any(Model.class))).thenThrow(new DuplicateModelException("Phi-4"));
        mockMvc.perform(put("/api/models/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    { "name": "Phi-4", "family": "Gemma", "parameterB": 4.3 }
                    """))
            .andExpect(status().isConflict())
            .andExpect(jsonPath("$.detail").value("Model named Phi-4 already exists"));
    }

    @Test
    public void deleteModel_existingId_returns204() throws Exception{
        mockMvc.perform(delete("/api/models/5"))
            .andExpect(status().isNoContent());

        verify(modelService).deleteModel(5L);
    }

    @Test
    public void deleteModel_unknownId_returns404() throws Exception{
        doThrow(new ModelNotFoundException(99L)).when(modelService).deleteModel(99L);
        mockMvc.perform(delete("/api/models/99"))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.detail").value("Model with id 99 not found"));
    }
}
