package edu.utvt.examenp.data.Repositorios;

import edu.utvt.examenp.data.entidades.Evaluacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EvaluacionRepositorios extends JpaRepository<Evaluacion, Long> {

}