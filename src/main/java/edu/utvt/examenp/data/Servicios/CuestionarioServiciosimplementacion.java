package edu.utvt.examenp.data.Servicios;

import edu.utvt.examenp.data.entidades.Cuestionario;
import edu.utvt.examenp.data.Repositorios.CuestionarioRepositorios;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class CuestionarioServiciosimplementacion implements CuestionarioServicios {

    @Autowired
    private CuestionarioRepositorios cuestionarioRepositorio;

    @Override
    @Transactional(readOnly = true)
    public List<Cuestionario> listarTodos() {
        return cuestionarioRepositorio.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Cuestionario> buscarPorId(Long id) {
        return cuestionarioRepositorio.findById(id);
    }

    @Override
    @Transactional
    public Cuestionario guardar(Cuestionario cuestionario) {
        return cuestionarioRepositorio.save(cuestionario);
    }

    @Override
    @Transactional
    public Cuestionario actualizar(Long id, Cuestionario cuestionario) {
        return cuestionarioRepositorio.findById(id).map(c -> {
            c.setPregunta1(cuestionario.getPregunta1());
            c.setPregunta2(cuestionario.getPregunta2());
            c.setPregunta3(cuestionario.getPregunta3());
            c.setComentario(cuestionario.getComentario());
            return cuestionarioRepositorio.save(c);
        }).orElseThrow(() -> new RuntimeException("Cuestionario no encontrado con id: " + id));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        cuestionarioRepositorio.deleteById(id);
    }
}