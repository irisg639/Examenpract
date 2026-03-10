package edu.utvt.examenp.controladores;

import edu.utvt.examenp.data.entidades.Maestros;
import edu.utvt.examenp.data.Servicios.MaestrosServicios;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/maestros")
@CrossOrigin(origins = "*")
public class MaestrosControladores {

    @Autowired
    private MaestrosServicios servicios;

    @GetMapping
    public List<Maestros> listar() {
        return servicios.listarTodos();
    }

    @PostMapping
    public Maestros crear(@RequestBody Maestros maestro) {
        return servicios.guardar(maestro);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        servicios.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}