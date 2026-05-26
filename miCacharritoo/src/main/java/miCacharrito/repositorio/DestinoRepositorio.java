package miCacharrito.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import miCacharrito.modelo.DestinoModelo;

@Repository
public interface DestinoRepositorio extends JpaRepository<DestinoModelo, Integer> {
}