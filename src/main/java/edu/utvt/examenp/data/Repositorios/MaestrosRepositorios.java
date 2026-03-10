package edu.utvt.examenp.data.Repositorios;

import edu.utvt.examenp.data.entidades.Maestros;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MaestrosRepositorios extends JpaRepository<Maestros, Long> {
    // JpaRepository ya incluye métodos como save, findAll, findById y deleteById
}