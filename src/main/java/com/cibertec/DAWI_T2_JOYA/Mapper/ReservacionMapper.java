package com.cibertec.DAWI_T2_JOYA.Mapper;

import com.cibertec.DAWI_T2_JOYA.infraestructure.entity.Equipo;
import com.cibertec.DAWI_T2_JOYA.infraestructure.entity.Reservacion;
import com.cibertec.DAWI_T2_JOYA.infraestructure.entity.Usuario;
import com.cibertec.DAWI_T2_JOYA.presentacion.dto.ReservacionDTO;
import com.cibertec.DAWI_T2_JOYA.presentacion.dto.ReservacionResponseDTO;

import java.util.List;
import java.util.stream.Collectors;

public class ReservacionMapper {

    public static Reservacion dtoToEntity (ReservacionDTO res, Equipo equipo, Usuario usuario){
        Reservacion entity=new Reservacion();
        entity.setReservacion(res.getReservacion());
        entity.setFecha(res.getFecha());
        entity.setHoraInicio(res.getHoraInicio());
        entity.setHoraFin(res.getHoraFin());
        entity.setUsuario(usuario);
        entity.setEquipo(equipo);
        return entity;
    }
    public static ReservacionResponseDTO toDTO (Reservacion reservacion){
        ReservacionResponseDTO dto = new ReservacionResponseDTO();
        dto.setReservacion(reservacion.getReservacion());
        dto.setFecha(reservacion.getFecha());
        dto.setHoraInicio(reservacion.getHoraInicio());
        dto.setHoraFin(reservacion.getHoraFin());
        dto.setNombreUsuario(reservacion.getUsuario().getNombre());
        dto.setNombreEquipo(reservacion.getEquipo().getNombre());
        dto.setEstadoEquipo(reservacion.getEquipo().getEstado().name());
        return dto;
    }

    public static List<ReservacionResponseDTO> listoDTO (List<Reservacion> reservacion){
        return  reservacion.stream().map(ReservacionMapper::toDTO)
                .collect(Collectors.toList());
    }
}
