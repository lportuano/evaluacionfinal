package com.itsqmet.evaluacionfinal.Repository;

import com.itsqmet.evaluacionfinal.Entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepositorio extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmail(String email);
}
