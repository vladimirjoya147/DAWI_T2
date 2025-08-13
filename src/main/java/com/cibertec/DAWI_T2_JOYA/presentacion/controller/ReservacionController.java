package com.cibertec.DAWI_T2_JOYA.presentacion.controller;

import com.cibertec.DAWI_T2_JOYA.infraestructure.service.ReservacionService;
import com.cibertec.DAWI_T2_JOYA.presentacion.dto.ReservacionDTO;
import com.cibertec.DAWI_T2_JOYA.presentacion.dto.ReservacionResponseDTO;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/reservacion")
public class ReservacionController {

    private final ReservacionService reservacionService;

    public ReservacionController(ReservacionService reservacionService) {
        this.reservacionService = reservacionService;
    }

    @GetMapping
    public ResponseEntity<List<ReservacionResponseDTO>> listaReservacion (){
        return ResponseEntity.ok(reservacionService.listaReservaciones());
    }

    @PostMapping
    public ResponseEntity<ReservacionResponseDTO> guardarReservacion (@RequestBody ReservacionDTO reservacionDTO){
        return ResponseEntity.ok(reservacionService.guardarReservacion(reservacionDTO));
    }
    @GetMapping("{id}")
    public ResponseEntity<ReservacionResponseDTO> obtenerReservacion (@PathVariable String id){
        return ResponseEntity.ok(reservacionService.obtenerRervacion(id));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> eliminarReservacion (@PathVariable String id){
        reservacionService.eliminarReservacion(id);
         return ResponseEntity.ok("producto "+ id +" eliminado" );
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<ReservacionResponseDTO>> listarPorNombre (@Param("nombre")String nombre){
        return ResponseEntity.ok(reservacionService.listarPorNombre(nombre));
    }

}
