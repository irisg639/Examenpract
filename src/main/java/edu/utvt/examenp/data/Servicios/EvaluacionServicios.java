package edu.utvt.examenp.data.Servicios;

import edu.utvt.examenp.data.entidades.Evaluacion;
import java.util.List;
import java.util.Optional;

public interface EvaluacionServicios {
    List<Evaluacion> listarTodos();
    Optional<Evaluacion> buscarPorId(Long id);
    Evaluacion guardar(Evaluacion evaluacion);
    Evaluacion actualizar(Long id, Evaluacion evaluacion);
    void eliminar(Long id);
}