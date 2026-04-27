package com.example.nails_studio.presentation.controller;

import com.example.nails_studio.application.command.studios.CreateStudioCommand;
import com.example.nails_studio.application.command.studios.DeleteStudioCommand;
import com.example.nails_studio.application.command.studios.UpdateStudioCommand;
import com.example.nails_studio.application.command.studios.handler.CreateStudioCommandHandler;
import com.example.nails_studio.application.command.studios.handler.DeleteStudioCommandHandler;
import com.example.nails_studio.application.command.studios.handler.UpdateStudioCommandHandler;
import com.example.nails_studio.application.query.studios.GetAllStudiosQuery;
import com.example.nails_studio.application.query.studios.GetStudioByIdQuery;
import com.example.nails_studio.application.query.studios.handler.GetAllStudiosQueryHandler;
import com.example.nails_studio.application.query.studios.handler.GetStudioByIdQueryHandler;
import com.example.nails_studio.domain.model.Studio;
import com.example.nails_studio.presentation.dto.StudioDto;
import com.example.nails_studio.presentation.mapper.StudioDtoMapper;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@RestController
@AllArgsConstructor
public class StudioController {

    private final CreateStudioCommandHandler createStudioCommandHandler;
    private final UpdateStudioCommandHandler updateStudioCommandHandler;
    private final DeleteStudioCommandHandler deleteStudioCommandHandler;
    private final GetStudioByIdQueryHandler getStudioByIdQueryHandler;
    private final GetAllStudiosQueryHandler getAllStudiosQueryHandler;
    private final StudioDtoMapper studioDtoMapper;

    @PostMapping("/studios")
    public ResponseEntity<StudioDto> createStudio(@RequestBody StudioDto studioDto) {
        try {
            CreateStudioCommand command = new CreateStudioCommand(
                    studioDto.getAddress(),
                    studioDto.getWorkingHours(),
                    studioDto.getPhoneNumber()
            );
            Studio studio = createStudioCommandHandler.handle(command);
            return new ResponseEntity<>(studioDtoMapper.toDto(studio), HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/studios/{id}")
    public ResponseEntity<StudioDto> getStudioById(@PathVariable Long id) {
        GetStudioByIdQuery query = new GetStudioByIdQuery(id);
        return getStudioByIdQueryHandler.handle(query)
                .map(studioDtoMapper::toDto)
                .map(studioDto -> new ResponseEntity<>(studioDto, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/studios")
    public ResponseEntity<List<StudioDto>> getAllStudios() {
        GetAllStudiosQuery query = new GetAllStudiosQuery();
        List<StudioDto> studios = getAllStudiosQueryHandler.handle(query).stream()
                .map(studioDtoMapper::toDto)
                .collect(Collectors.toList());
        return new ResponseEntity<>(studios, HttpStatus.OK);
    }

    @PutMapping("/studios/{id}")
    public ResponseEntity<StudioDto> updateStudio(@PathVariable Long id, @RequestBody StudioDto studioDto) {
        try {
            UpdateStudioCommand command = new UpdateStudioCommand(
                    id,
                    studioDto.getAddress(),
                    studioDto.getWorkingHours(),
                    studioDto.getPhoneNumber()
            );
            Studio updatedStudio = updateStudioCommandHandler.handle(command);
            return new ResponseEntity<>(studioDtoMapper.toDto(updatedStudio), HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/studios/{id}")
    public ResponseEntity<Void> deleteStudio(@PathVariable Long id) {
        try {
            DeleteStudioCommand command = new DeleteStudioCommand(id);
            deleteStudioCommandHandler.handle(command);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
