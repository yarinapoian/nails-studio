package com.example.nails_studio.presentation.controller;

import com.example.nails_studio.application.usecase.studios.CreateStudioUseCase;
import com.example.nails_studio.application.usecase.studios.DeleteStudioUseCase;
import com.example.nails_studio.application.usecase.studios.GetStudioUseCase;
import com.example.nails_studio.application.usecase.studios.UpdateStudioUseCase;
import com.example.nails_studio.domain.model.Studio;
import com.example.nails_studio.presentation.dto.StudioDto;
import com.example.nails_studio.presentation.mapper.StudioDtoMapper;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@AllArgsConstructor
public class StudioController {

    private final CreateStudioUseCase createStudioUseCase;
    private final GetStudioUseCase getStudioUseCase;
    private final UpdateStudioUseCase updateStudioUseCase;
    private final DeleteStudioUseCase deleteStudioUseCase;
    private final StudioDtoMapper studioDtoMapper;

    @PostMapping("/studios")
    public ResponseEntity<StudioDto> createStudio(@RequestBody StudioDto studioDto) {
        Studio studio = createStudioUseCase.createStudio(
                studioDto.getAddress(),
                studioDto.getWorkingHours(),
                studioDto.getPhoneNumber()
        );
        return new ResponseEntity<>(studioDtoMapper.toDto(studio), HttpStatus.CREATED);
    }

    @GetMapping("/studios/{id}")
    public ResponseEntity<StudioDto> getStudioById(@PathVariable Long id) {
        return getStudioUseCase.getStudioById(id)
                .map(studioDtoMapper::toDto)
                .map(studioDto -> new ResponseEntity<>(studioDto, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/studios")
    public ResponseEntity<List<StudioDto>> getAllStudios() {
        List<StudioDto> studios = getStudioUseCase.getAllStudios().stream()
                .map(studioDtoMapper::toDto)
                .collect(Collectors.toList());
        return new ResponseEntity<>(studios, HttpStatus.OK);
    }

    @PutMapping("/studios/{id}")
    public ResponseEntity<StudioDto> updateStudio(@PathVariable Long id, @RequestBody StudioDto studioDto) {
        return getStudioUseCase.getStudioById(id)
                .map(existingStudio -> {
                    existingStudio.setAddress(studioDto.getAddress());
                    existingStudio.setWorkingHours(studioDto.getWorkingHours());
                    existingStudio.setPhoneNumber(studioDto.getPhoneNumber());
                    Studio updatedStudio = updateStudioUseCase.updateStudio(existingStudio);
                    return new ResponseEntity<>(studioDtoMapper.toDto(updatedStudio), HttpStatus.OK);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/studios/{id}")
    public ResponseEntity<Void> deleteStudio(@PathVariable Long id) {
        deleteStudioUseCase.deleteStudioById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
