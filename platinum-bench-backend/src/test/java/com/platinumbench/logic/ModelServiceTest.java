package com.platinumbench.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.platinumbench.persistence.ModelRepository;

import com.platinumbench.domain.Model;
import com.platinumbench.logic.exception.DuplicateModelException;
import com.platinumbench.logic.exception.ModelNotFoundException;

@ExtendWith(MockitoExtension.class)
public class ModelServiceTest {
    @Mock
    private ModelRepository modelRepository;

    @InjectMocks
    private ModelService modelService;

    @Test
    public void getAllModels_returnsEveryModelFromRepository() throws Exception{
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

        when(modelRepository.getAll()).thenReturn(List.of(phiModel, gemmaModel));
        List<Model> allModels = modelService.getAllModels();
        assertEquals(List.of(phiModel, gemmaModel), allModels);
    }

    @Test
    public void getModelById_existingId_returnsModel(){
        Model mockModel = new Model(
            5L,
            "Phi-4",
            "Phi",
            new BigDecimal("14.7")
        );

        when(modelRepository.getById(5L)).thenReturn(Optional.of(mockModel));
        Optional<Model> modelById = modelService.getModelById(5L);
        assertEquals(mockModel, modelById.get());
    }

    @Test
    public void getModelByName_existingName_returnsListWithThatModel(){
        Model mockModel = new Model(
            5L,
            "Phi-4",
            "Phi",
            new BigDecimal("14.7")
        );

        when(modelRepository.getByName("Phi-4")).thenReturn(Optional.of(mockModel));
        List<Model> modelsByName = modelService.getModelByName("Phi-4");
        assertEquals(List.of(mockModel), modelsByName);
    }

    @Test
    public void getModelByName_unknownName_returnsEmptyList(){
        List<Model> modelsByName = modelService.getModelByName("Nope-1B");
        assertEquals(List.of(), modelsByName);
    }

    @Test
    public void createModel_newName_savesAndReturnsModel(){
        Model newModel = new Model(
            null,
            "Phi-4",
            "Phi",
            new BigDecimal("14.7")
        );

        Model savedModel = new Model(
            5L,
            "Phi-4",
            "Phi",
            new BigDecimal("14.7")
        );

        when(modelRepository.create(newModel)).thenReturn(savedModel);
        Model createdModel = modelService.createModel(newModel);
        assertEquals(savedModel, createdModel);
    }

    @Test
    public void createModel_duplicateName_throwsAndDoesNotSave(){
        Model existingModel = new Model(
            5L,
            "Phi-4",
            "Phi",
            new BigDecimal("14.7")
        );

        Model newModel = new Model(
            null,
            "Phi-4",
            "Phi",
            new BigDecimal("14.7")
        );

        when(modelRepository.getByName("Phi-4")).thenReturn(Optional.of(existingModel));
        DuplicateModelException ex = assertThrows(
            DuplicateModelException.class,
            () -> modelService.createModel(newModel)
        );

        assertEquals("Model named Phi-4 already exists", ex.getMessage());
        verify(modelRepository, never()).create(any());
    }

    @Test
    public void updateModel_unknownId_throwsNotFoundAndDoesNotSave(){
        Model changedModel = new Model(
            99L,
            "Phi-4",
            "Phi",
            new BigDecimal("14.7")
        );

        ModelNotFoundException ex = assertThrows(
            ModelNotFoundException.class,
            () -> modelService.updateModel(99L, changedModel)
        );

        assertEquals("Model with id 99 not found", ex.getMessage());
        verify(modelRepository, never()).update(any());
    }

    @Test
    public void updateModel_nameTakenByOtherModel_throwsDuplicateAndDoesNotSave(){
        Model modelBeingEdited = new Model(
            1L,
            "Gemma 4",
            "Gemma",
            new BigDecimal("4.3")
        );

        Model otherModel = new Model(
            5L,
            "Phi-4",
            "Phi",
            new BigDecimal("14.7")
        );

        Model changedModel = new Model(
            1L,
            "Phi-4",
            "Gemma",
            new BigDecimal("4.3")
        );

        when(modelRepository.getById(1L)).thenReturn(Optional.of(modelBeingEdited));
        when(modelRepository.getByName("Phi-4")).thenReturn(Optional.of(otherModel));
        DuplicateModelException ex = assertThrows(
            DuplicateModelException.class,
            () -> modelService.updateModel(1L, changedModel)
        );

        assertEquals("Model named Phi-4 already exists", ex.getMessage());
        verify(modelRepository, never()).update(any());
    }

    @Test
    public void updateModel_keepsOwnName_savesAndReturnsModel(){
        Model existingModel = new Model(
            5L,
            "Phi-4",
            "Phi",
            new BigDecimal("14.7")
        );

        Model changedModel = new Model(
            5L,
            "Phi-4",
            "Phi",
            new BigDecimal("14.8")
        );

        when(modelRepository.getById(5L)).thenReturn(Optional.of(existingModel));
        when(modelRepository.getByName("Phi-4")).thenReturn(Optional.of(existingModel));
        when(modelRepository.update(changedModel)).thenReturn(changedModel);
        Model updatedModel = modelService.updateModel(5L, changedModel);
        assertEquals(changedModel, updatedModel);
    }

    @Test
    public void deleteModel_unknownId_throwsNotFound(){
        ModelNotFoundException ex = assertThrows(
            ModelNotFoundException.class,
            () -> modelService.deleteModel(99L)
        );

        assertEquals("Model with id 99 not found", ex.getMessage());
        verify(modelRepository, never()).delete(any());
    }

    @Test
    public void deleteModel_existingId_callsDelete(){
        Model mockModel = new Model(
            5L,
            "Gemma 4",
            "Gemma",
            new BigDecimal("14.7")
        );

        when(modelRepository.getById(5L)).thenReturn(Optional.of(mockModel));
        modelService.deleteModel(5L);
        verify(modelRepository).delete(5L);
    }
}
