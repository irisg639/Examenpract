package edu.utvt.examenp.controladores;

import edu.utvt.examenp.data.entidades.Cuestionario;
import edu.utvt.examenp.data.Servicios.CuestionarioServicios;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cuestionarios")
@CrossOrigin(origins = "*")
public class CuestionarioControladores {

    @Autowired
    private CuestionarioServicios servicios;

    @GetMapping
    public List<Cuestionario> listar() {
        return servicios.listarTodos();
    }

    @PostMapping
    public Cuestionario crear(@RequestBody Cuestionario cuestionario) {
        return servicios.guardar(cuestionario);
    }
}