package com.itsqmet.evaluacionfinal.Repository;

import com.itsqmet.evaluacionfinal.Entity.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReservaRepositorio extends JpaRepository<Reserva, Long> {

    List<Reserva> findByUsuarioId(Long usuarioId);
}