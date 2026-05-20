package miCacharrito.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "automovil")
public class AutomovilModelo {

    @Id
    @Column(name = "id_automovil")
    private Integer idAutomovil;

    @Column(name = "numero_automovil", length = 50, nullable = false, unique = true)
    private String numeroAutomovil;

    @Column(name = "capacidad", nullable = false)
    private Integer capacidad;

    public AutomovilModelo() {}

    public AutomovilModelo(Integer idAutomovil, String numeroAutomovil, Integer capacidad) {
        this.idAutomovil = idAutomovil;
        this.numeroAutomovil = numeroAutomovil;
        this.capacidad = capacidad;
    }

    public Integer getIdAutomovil() { return idAutomovil; }
    public void setIdAutomovil(Integer idAutomovil) { this.idAutomovil = idAutomovil; }

    public String getNumeroAutomovil() { return numeroAutomovil; }
    public void setNumeroAutomovil(String numeroAutomovil) { this.numeroAutomovil = numeroAutomovil; }

    public Integer getCapacidad() { return capacidad; }
    public void setCapacidad(Integer capacidad) { this.capacidad = capacidad; }

    public Integer obtenerCapacidad() { return this.capacidad; }
}