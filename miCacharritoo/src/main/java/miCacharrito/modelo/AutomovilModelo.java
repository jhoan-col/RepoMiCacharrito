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

    @Column(name = "numero_auto", nullable = false, unique = true)
    private Integer numeroAuto;

    @Column(name = "destino", length = 100, nullable = false)
    private String destino;

    @Column(name = "hora_salida", length = 10, nullable = false)
    private String horaSalida;

    @Column(name = "capacidad_puestos", nullable = false)
    private Integer capacidadPuestos;

    @Column(name = "estado", length = 20)
    private String estado;

    public AutomovilModelo() {}

    public AutomovilModelo(Integer idAutomovil, Integer numeroAuto, String destino,
                           String horaSalida, Integer capacidadPuestos, String estado) {
        this.idAutomovil = idAutomovil;
        this.numeroAuto = numeroAuto;
        this.destino = destino;
        this.horaSalida = horaSalida;
        this.capacidadPuestos = capacidadPuestos;
        this.estado = estado;
    }

    public Integer getIdAutomovil() { return idAutomovil; }
    public void setIdAutomovil(Integer idAutomovil) { this.idAutomovil = idAutomovil; }

    public Integer getNumeroAuto() { return numeroAuto; }
    public void setNumeroAuto(Integer numeroAuto) { this.numeroAuto = numeroAuto; }

    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }

    public String getHoraSalida() { return horaSalida; }
    public void setHoraSalida(String horaSalida) { this.horaSalida = horaSalida; }

    public Integer getCapacidadPuestos() { return capacidadPuestos; }
    public void setCapacidadPuestos(Integer capacidadPuestos) { this.capacidadPuestos = capacidadPuestos; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}