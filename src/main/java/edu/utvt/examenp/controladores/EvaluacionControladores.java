package edu.utvt.examenp.controladores;

import edu.utvt.examenp.data.entidades.Evaluacion;
import edu.utvt.examenp.data.Servicios.EvaluacionServicios;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/evaluaciones")
@CrossOrigin(origins = "*")
public class EvaluacionControladores  {

    @Autowired
    private EvaluacionServicios servicios;

    @GetMapping
    public List<Evaluacion> listar() {
        return servicios.listarTodos();
    }

    @PostMapping
    public Evaluacion crear(@RequestBody Evaluacion evaluacion) {
        // Al guardar, el servicio calculará el puntaje final automáticamente
        return servicios.guardar(evaluacion);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Evaluacion> obtener(@PathVariable Long id) {
        return servicios.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        servicios.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}