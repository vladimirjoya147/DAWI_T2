package com.cibertec.DAWI_T2_JOYA.infraestructure.implement;

import com.cibertec.DAWI_T2_JOYA.Mapper.ReservacionMapper;
import com.cibertec.DAWI_T2_JOYA.infraestructure.entity.Equipo;
import com.cibertec.DAWI_T2_JOYA.infraestructure.entity.Reservacion;
import com.cibertec.DAWI_T2_JOYA.infraestructure.entity.Usuario;
import com.cibertec.DAWI_T2_JOYA.infraestructure.jpa.EquipoRepository;
import com.cibertec.DAWI_T2_JOYA.infraestructure.jpa.ReservacionRepository;
import com.cibertec.DAWI_T2_JOYA.infraestructure.jpa.UsuarioRepository;
import com.cibertec.DAWI_T2_JOYA.infraestructure.service.ReservacionService;
import com.cibertec.DAWI_T2_JOYA.presentacion.dto.ReservacionDTO;
import com.cibertec.DAWI_T2_JOYA.presentacion.dto.ReservacionResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ReservacionServiceImple implements ReservacionService {

    private final EquipoRepository equipoRepository;
    private final ReservacionRepository reservacionRepository;
    private final UsuarioRepository usuarioRepository;

    public ReservacionServiceImple(EquipoRepository equipoRepository, ReservacionRepository reservacionRepository, UsuarioRepository usuarioRepository) {
        this.equipoRepository = equipoRepository;
        this.reservacionRepository = reservacionRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public List<ReservacionResponseDTO> listaReservaciones() {
        return ReservacionMapper.listoDTO(reservacionRepository.findAll());
    }

    @Override
    public ReservacionResponseDTO guardarReservacion(ReservacionDTO reservaDTO) {
        boolean existeConflicto = reservacionRepository.existsByEquipo_IdAndFechaAndHoraInicioLessThanAndHoraFinGreaterThan(
                reservaDTO.getEquipoId(),
                reservaDTO.getFecha(),
                reservaDTO.getHoraFin(),
                reservaDTO.getHoraInicio()
        );
        if (existeConflicto) {
            throw new RuntimeException("El equipo ya está reservado en ese horario");
        }
        Equipo equipo = equipoRepository.findById(reservaDTO.getEquipoId())
                .orElseThrow(()->new RuntimeException("No se econtro el equipo"));
        Usuario usuario = usuarioRepository.findById(reservaDTO.getUsuarioId())
                .orElseThrow(()->new RuntimeException("Usuario no encontrado"));
        Reservacion mapeo = ReservacionMapper.dtoToEntity(reservaDTO, equipo, usuario);
        Reservacion guardado = reservacionRepository.save(mapeo);
        return ReservacionMapper.toDTO(guardado);
    }

    @Override
    public ReservacionResponseDTO obtenerRervacion(String numReservacion) {
        Reservacion reservacion = reservacionRepository.findById(numReservacion)
                .orElseThrow(()->new RuntimeException("reservacion no encontrada"));
        return ReservacionMapper.toDTO(reservacion);
    }

    @Override
    public void eliminarReservacion(String numReservacion) {
        if(!reservacionRepository.existsById(numReservacion)){
            throw new RuntimeException("Reservacion no encontrada");
        }
        reservacionRepository.deleteById(numReservacion);
    }

    @Override
    public List<ReservacionResponseDTO> listarPorNombre(String nombre) {
        List<Reservacion> listar = reservacionRepository.findByEquipo_NombreContaining(nombre);
        return ReservacionMapper.listoDTO(listar);
    }


}
