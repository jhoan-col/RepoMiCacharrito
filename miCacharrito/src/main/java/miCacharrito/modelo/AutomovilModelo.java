package miCacharrito.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "automoviles")
public class AutomovilModelo {

    @Id
    @Column(name = "id_automovil")
    private String idAutomovil;

    @Column(name = "capacidad")
    private int capacidad;

    @Column(name = "numero_automovil")
    private int numeroAutomovil;

    public AutomovilModelo() {

    }

    public AutomovilModelo(String idAutomovil, int capacidad, int numeroAutomovil) {
        this.idAutomovil = idAutomovil;
        this.capacidad = capacidad;
        this.numeroAutomovil = numeroAutomovil;
    }

    public String getIdAutomovil() {
        return idAutomovil;
    }

    public void setIdAutomovil(String idAutomovil) {
        this.idAutomovil = idAutomovil;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public int getNumeroAutomovil() {
        return numeroAutomovil;
    }

    public void setNumeroAutomovil(int numeroAutomovil) {
        this.numeroAutomovil = numeroAutomovil;
    }
}