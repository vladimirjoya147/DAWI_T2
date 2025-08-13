package com.cibertec.DAWI_T2_JOYA.infraestructure.service;

import com.cibertec.DAWI_T2_JOYA.presentacion.dto.ReservacionDTO;
import com.cibertec.DAWI_T2_JOYA.presentacion.dto.ReservacionResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;

public interface ReservacionService {
    public List<ReservacionResponseDTO> listaReservaciones();
    public ReservacionResponseDTO guardarReservacion (ReservacionDTO reservacionDTO);
    public ReservacionResponseDTO obtenerRervacion (String numReservacion);
    public void eliminarReservacion (String numReservacion);
    public List<ReservacionResponseDTO>  listarPorNombre(String nombre);

}
