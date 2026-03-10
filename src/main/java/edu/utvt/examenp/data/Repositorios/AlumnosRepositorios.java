package edu.utvt.examenp.data.Repositorios;

import edu.utvt.examenp.data.entidades.Alumnos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlumnosRepositorios extends JpaRepository<Alumnos, Long> {

}