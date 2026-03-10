package edu.utvt.examenp.data.Servicios;

import edu.utvt.examenp.data.entidades.Alumnos;
import java.util.List;
import java.util.Optional;

public interface AlumnosServicios {
    List<Alumnos> listarTodos();
    Optional<Alumnos> buscarPorId(Long id);
    Alumnos guardar(Alumnos alumno);
    Alumnos actualizar(Long id, Alumnos alumno);
    void eliminar(Long id);
}