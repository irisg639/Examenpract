package edu.utvt.examenp.controladores;

import edu.utvt.examenp.data.entidades.Alumnos;
import edu.utvt.examenp.data.Servicios.AlumnosServicios;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alumnos")
@CrossOrigin(origins = "*")
public class AlumnosControladores {

    @Autowired
    private AlumnosServicios servicios;

    @GetMapping
    public List<Alumnos> listar() {
        return servicios.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Alumnos> obtener(@PathVariable Long id) {
        return servicios.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Alumnos crear(@RequestBody Alumnos alumno) {
        return servicios.guardar(alumno);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Alumnos> actualizar(@PathVariable Long id, @RequestBody Alumnos alumno) {
        return ResponseEntity.ok(servicios.actualizar(id, alumno));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        servicios.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}