package edu.utvt.examenp.data.Servicios;

import edu.utvt.examenp.data.entidades.Maestros;
import java.util.List;
import java.util.Optional;

public interface MaestrosServicios {
    List<Maestros> listarTodos();
    Optional<Maestros> buscarPorId(Long id);
    Maestros guardar(Maestros maestro);
    Maestros actualizar(Long id, Maestros maestro);
    void eliminar(Long id);
}