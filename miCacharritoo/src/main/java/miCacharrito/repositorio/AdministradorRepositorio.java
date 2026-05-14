package miCacharrito.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import miCacharrito.modelo.AdministradorModelo;

@Repository
public interface AdministradorRepositorio
extends JpaRepository<AdministradorModelo, Integer> {

    public List<AdministradorModelo> findByUsuario(String usuario);

    public AdministradorModelo findByUsuarioAndContraseña(
            String usuario,
            String contraseña);
}