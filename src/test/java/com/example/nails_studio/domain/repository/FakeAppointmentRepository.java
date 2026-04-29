package com.example.nails_studio.domain.repository;

import com.example.nails_studio.modules.appointment.domain.model.Appointment;
import com.example.nails_studio.modules.appointment.domain.repository.AppointmentRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

public class FakeAppointmentRepository implements AppointmentRepository {

    private final List<Appointment> appointments = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(0);

    @Override
    public Optional<Appointment> findById(Long id) {
        return appointments.stream().filter(appointment -> appointment.getId().equals(id)).findFirst();
    }

    @Override
    public List<Appointment> findAll() {
        return new ArrayList<>(appointments);
    }

    @Override
    public Appointment save(Appointment appointment) {
        if (appointment.getId() == null) {
            appointment.setId(idCounter.incrementAndGet());
        } else {
            appointments.removeIf(a -> a.getId().equals(appointment.getId()));
        }
        appointments.add(appointment);
        return appointment;
    }

    @Override
    public void deleteById(Long id) {
        appointments.removeIf(appointment -> appointment.getId().equals(id));
    }

    public void clear() {
        appointments.clear();
        idCounter.set(0);
    }
}
