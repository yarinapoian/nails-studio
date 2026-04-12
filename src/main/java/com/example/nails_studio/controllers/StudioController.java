package com.example.nails_studio.controllers;

import com.example.nails_studio.controllers.requests.CreateStudioRequest;
import com.example.nails_studio.controllers.requests.UpdateStudioRequest;
import com.example.nails_studio.exceptions.NotFoundException;
import com.example.nails_studio.models.Studio;
import com.example.nails_studio.repositories.StudioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class StudioController {
    private final StudioRepository studioRepository;

    public StudioController(StudioRepository studioRepository) {
        this.studioRepository = studioRepository;
    }

    @GetMapping("/studios")
    public List<Studio> getAllStudios() {
        return studioRepository.findAll();
    }

    @GetMapping("/studios/{id}")
    public Studio getStudioById(@PathVariable("id") Long id) {
        return studioRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Студії не знайдено, тєряйся"));
    }

    @PostMapping("/studios")
    public Studio postCreateStudio(@RequestBody CreateStudioRequest request) {
        request.validate();
        Studio studioToCreate = new Studio();
        studioToCreate.setAddress(request.getAddress());
        studioToCreate.setWorkingHours(request.getWorkingHours());
        studioToCreate.setPhoneNumber(request.getPhoneNumber());


        studioRepository.save(studioToCreate);
        return studioToCreate;
    }

    @PutMapping("studios/{id}")
    public Studio putUpdateStudio(@RequestBody UpdateStudioRequest request, @PathVariable("id") Long id) {
        request.validate();
        Studio studioToUpdate = studioRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Студії не знайдено, тєряйся"));
        studioToUpdate.setAddress(request.getAddress());
        studioToUpdate.setWorkingHours(request.getWorkingHours());
        studioToUpdate.setPhoneNumber(request.getPhoneNumber());

        studioRepository.save(studioToUpdate);
        return studioToUpdate;

    }

    @DeleteMapping("studios/{id}")
    public ResponseEntity<?> deleteStudio(@PathVariable("id") Long id) {
        if (! studioRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Студії не знайдено, тєряйся");
        }
        studioRepository.deleteById(id);

        return ResponseEntity.ok("Студію успішно видалено");
    }
    /*
        CRUD API NAMING
        Уявимо, що ми маніпулюємо сутністю Article
        -------------------------------------------------------------------------------------------------
        | Отримати всі сутності        | GET /articles         | @GetMapping                            |
        | Отримати конкретну сутність  | GET /articles/{id}    | @GetMapping                            |
        | Створити нову сутність       | POST /articles        | @PostMapping                           |
        | Оновити конкретну сутність   | PUT /articles/{id}    | @PutMapping (PUT - підвид POST)        |
        | Видалити конкретну сутність: | DELETE /articles/{id} | @DeleteMapping (DELETE - підвид POST)  |
        -------------------------------------------------------------------------------------------------


        Коди помилок:

        400 - неправильно передані дані в запиті (взагалі некоректний json, біліберда яку север не може почитати)
        422 - помилка валідації (наприклад некоректний email).

        401 - неавторизований (тобто анонім, гість, не має доступу)
        403 - немає дозволу (тобто авторизований, але має недостатньо прав (наприклад юзер, але не адмін)

     */
}
