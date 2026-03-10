package edu.utvt.examenp.data.Servicios;

import edu.utvt.examenp.data.entidades.Evaluacion;
import edu.utvt.examenp.data.Repositorios.EvaluacionRepositorios;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EvaluacionServiciosimplementacion implements EvaluacionServicios {

    @Autowired
    private EvaluacionRepositorios evaluacionRepositorio;

    @Override
    @Transactional(readOnly = true)
    public List<Evaluacion> listarTodos() {
        return evaluacionRepositorio.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Evaluacion> buscarPorId(Long id) {
        return evaluacionRepositorio.findById(id);
    }

    @Override
    @Transactional
    public Evaluacion guardar(Evaluacion evaluacion) {
        return evaluacionRepositorio.save(evaluacion);
    }

    @Override
    @Transactional
    public Evaluacion actualizar(Long id, Evaluacion evaluacion) {
        return evaluacionRepositorio.findById(id).map(e -> {
            e.setEvaluador(evaluacion.getEvaluador());
            e.setEvaluado(evaluacion.getEvaluado());
            e.setCuestionario(evaluacion.getCuestionario());
            e.setPuntajeFinal(evaluacion.getPuntajeFinal());
            return evaluacionRepositorio.save(e);
        }).orElseThrow(() -> new RuntimeException("Evaluación no encontrada con id: " + id));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        evaluacionRepositorio.deleteById(id);
    }
}