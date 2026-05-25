package miCacharrito.repositorio;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import miCacharrito.modelo.UsuarioModelo;

@Repository
public interface UsuarioRepositorio extends JpaRepository<UsuarioModelo, Integer> {

<<<<<<< HEAD
    UsuarioModelo findByCedula(String cedula);
    List<UsuarioModelo> findByNombre(String nombre);
=======
    public List<UsuarioModelo> findByNombre(String nombre);

    public List<UsuarioModelo> findByApellidos(String apellidos);

    @Query("SELECT u FROM UsuarioModelo u WHERE u.cedula = :cedula")
    public List<UsuarioModelo> findByCedula(String cedula);
>>>>>>> Sebastian

}