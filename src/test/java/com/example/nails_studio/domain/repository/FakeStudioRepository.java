package com.example.nails_studio.domain.repository;

import com.example.nails_studio.modules.appointment.domain.model.Studio;
import com.example.nails_studio.modules.appointment.domain.repository.StudioRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

public class FakeStudioRepository implements StudioRepository {

    private final List<Studio> studios = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(0);

    @Override
    public Optional<Studio> findById(Long id) {
        return studios.stream().filter(studio -> studio.getId().equals(id)).findFirst();
    }

    @Override
    public List<Studio> findAll() {
        return new ArrayList<>(studios);
    }

    @Override
    public Studio save(Studio studio) {
        if (studio.getId() == null) {
            studio.setId(idCounter.incrementAndGet());
        } else {
            studios.removeIf(s -> s.getId().equals(studio.getId()));
        }
        studios.add(studio);
        return studio;
    }

    @Override
    public void deleteById(Long id) {
        studios.removeIf(studio -> studio.getId().equals(id));
    }

    public void clear() {
        studios.clear();
        idCounter.set(0);
    }
}
