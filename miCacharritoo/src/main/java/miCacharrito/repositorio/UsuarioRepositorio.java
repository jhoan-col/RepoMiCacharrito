package miCacharrito.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import miCacharrito.modelo.UsuarioModelo;

@Repository
public interface UsuarioRepositorio 
extends JpaRepository<UsuarioModelo, String>{

    public List<UsuarioModelo> findByNombre(String nombre);

    public List<UsuarioModelo> findByApellidos(String apellidos);

    public List<UsuarioModelo> findByCedula(String cedula);

}