package org.jax.assistant.repository;

import org.jax.assistant.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    @Query("from Appointment a where a.userName=:userName and a.idCard=:idCard and a.department=:department and a.date=:date and a.time=:time")
    Appointment findByAppointment(String userName, String idCard, String department, String date, String time);
}
