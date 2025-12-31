package com.itsqmet.evaluacionfinal.Service;
import com.itsqmet.evaluacionfinal.Entity.Reserva;
import com.itsqmet.evaluacionfinal.Repository.ReservaRepositorio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ReservaServicio {

    @Autowired
    private ReservaRepositorio reservaRepositorio;

    public List<Reserva> listarReservas() {
        return reservaRepositorio.findAll();
    }

    public void guardarReserva(Reserva reserva) {
        reservaRepositorio.save(reserva);
    }

    public void eliminarReserva(Long id) {
        reservaRepositorio.deleteById(id);
    }

    public List<Reserva> listarPorUsuario(Long usuarioId) {
        return reservaRepositorio.findByUsuarioId(usuarioId);
    }

    public Optional<Reserva> buscarPorId(Long id) {
        return reservaRepositorio.findById(id);
    }
}