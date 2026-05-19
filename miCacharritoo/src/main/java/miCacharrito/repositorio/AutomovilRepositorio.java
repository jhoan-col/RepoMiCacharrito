package miCacharrito.repositorio;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import miCacharrito.modelo.AutomovilModelo;

@Repository
public interface AutomovilRepositorio extends JpaRepository<AutomovilModelo, Integer> {

    List<AutomovilModelo> findByDestino(String destino);
    List<AutomovilModelo> findByEstado(String estado);
    List<AutomovilModelo> findByDestinoAndEstado(String destino, String estado);
}