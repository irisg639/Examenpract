package edu.utvt.examenp.data.Servicios;

import edu.utvt.examenp.data.entidades.Cuestionario;
import java.util.List;
import java.util.Optional;

public interface CuestionarioServicios {
    List<Cuestionario> listarTodos();
    Optional<Cuestionario> buscarPorId(Long id);
    Cuestionario guardar(Cuestionario cuestionario);
    Cuestionario actualizar(Long id, Cuestionario cuestionario);
    void eliminar(Long id);
}