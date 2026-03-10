package edu.utvt.examenp.data.Servicios;

import edu.utvt.examenp.data.entidades.Alumnos;
import edu.utvt.examenp.data.Repositorios.AlumnosRepositorios;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class AlumnosServiciosimplementacion implements AlumnosServicios {

    @Autowired
    private AlumnosRepositorios alumnosRepositorio;

    @Override
    @Transactional(readOnly = true)
    public List<Alumnos> listarTodos() {
        return alumnosRepositorio.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Alumnos> buscarPorId(Long id) {
        return alumnosRepositorio.findById(id);
    }

    @Override
    @Transactional
    public Alumnos guardar(Alumnos alumno) {
        return alumnosRepositorio.save(alumno);
    }

    @Override
    @Transactional
    public Alumnos actualizar(Long id, Alumnos alumno) {
        return alumnosRepositorio.findById(id).map(a -> {
            a.setNombre(alumno.getNombre());
            a.setMatricula(alumno.getMatricula());
            return alumnosRepositorio.save(a);
        }).orElseThrow(() -> new RuntimeException("Alumno no encontrado con id: " + id));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        alumnosRepositorio.deleteById(id);
    }
}