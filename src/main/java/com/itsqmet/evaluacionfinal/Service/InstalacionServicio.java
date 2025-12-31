package com.itsqmet.evaluacionfinal.Service;

import com.itsqmet.evaluacionfinal.Entity.Instalacion;
import com.itsqmet.evaluacionfinal.Repository.InstalacionRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class InstalacionServicio {

    @Autowired
    private InstalacionRepositorio instalacionRepositorio;

    public List<Instalacion> listarInstalaciones() {
        return instalacionRepositorio.findAll();
    }

    public void guardarInstalacion(Instalacion instalacion) {
        instalacionRepositorio.save(instalacion);
    }

    public void eliminarInstalacion(Long id) {
        instalacionRepositorio.deleteById(id);
    }

    public Optional<Instalacion> buscarPorId(Long id) {
        return instalacionRepositorio.findById(id);
    }
}