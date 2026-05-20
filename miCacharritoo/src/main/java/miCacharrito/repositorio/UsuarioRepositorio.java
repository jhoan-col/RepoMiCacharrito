package miCacharrito.repositorio;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import miCacharrito.modelo.UsuarioModelo;

@Repository
public interface UsuarioRepositorio extends JpaRepository<UsuarioModelo, Integer> {

    UsuarioModelo findByCedula(String cedula);
    List<UsuarioModelo> findByNombre(String nombre);

}