package miCacharrito.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import miCacharrito.modelo.AutomovilModelo;

@Repository
public interface AutomovilRepositorio extends JpaRepository<AutomovilModelo, Integer> {
}