package edu.utvt.examenp.data.Repositorios;

import edu.utvt.examenp.data.entidades.Cuestionario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CuestionarioRepositorios extends JpaRepository<Cuestionario, Long> {
}