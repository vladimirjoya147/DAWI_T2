package com.cibertec.DAWI_T2_JOYA.infraestructure.jpa;

import com.cibertec.DAWI_T2_JOYA.infraestructure.entity.Reservacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface ReservacionRepository extends JpaRepository<Reservacion, String> {

    boolean existsByEquipo_IdAndFechaAndHoraInicioLessThanAndHoraFinGreaterThan(
            Integer equipoId,
            LocalDate fecha,
            LocalTime horaFin,
            LocalTime horaInicio
    );

    public List<Reservacion> findByEquipo_NombreContaining(String nombre);

}
