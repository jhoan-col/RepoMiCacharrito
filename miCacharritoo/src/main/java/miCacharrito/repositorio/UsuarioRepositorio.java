package miCacharrito.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import miCacharrito.modelo.UsuarioModelo;

@Repository
public interface UsuarioRepositorio extends JpaRepository<UsuarioModelo, Integer> {
    UsuarioModelo findByCedula(String cedula);
    UsuarioModelo findByUsuario(String usuario);
}