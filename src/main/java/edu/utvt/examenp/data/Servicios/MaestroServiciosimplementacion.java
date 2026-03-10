package edu.utvt.examenp.data.Servicios;

import edu.utvt.examenp.data.entidades.Maestros;
import edu.utvt.examenp.data.Repositorios.MaestrosRepositorios;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class MaestroServiciosimplementacion implements MaestrosServicios {

    @Autowired
    private MaestrosRepositorios maestrosRepositorio;

    @Override
    @Transactional(readOnly = true)
    public List<Maestros> listarTodos() {
        return maestrosRepositorio.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Maestros> buscarPorId(Long id) {
        return maestrosRepositorio.findById(id);
    }

    @Override
    @Transactional
    public Maestros guardar(Maestros maestro) {
        return maestrosRepositorio.save(maestro);
    }

    @Override
    @Transactional
    public Maestros actualizar(Long id, Maestros maestro) {
        return maestrosRepositorio.findById(id).map(m -> {
            m.setNombre(maestro.getNombre());
            m.setEspecialidad(maestro.getEspecialidad());
            return maestrosRepositorio.save(m);
        }).orElseThrow(() -> new RuntimeException("Maestro no encontrado con id: " + id));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        maestrosRepositorio.deleteById(id);
    }
}