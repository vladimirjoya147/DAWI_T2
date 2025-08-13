package com.cibertec.DAWI_T2_JOYA.infraestructure.jpa;

import com.cibertec.DAWI_T2_JOYA.infraestructure.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
}
