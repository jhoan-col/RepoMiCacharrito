package miCacharrito.modelo;

import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "viajes")
public class ViajesModelo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_viaje")
    private Long idViaje;

    @ManyToOne
    @JoinColumn(name = "id_automovil", nullable = false)
    private AutomovilModelo idAutomovil;

    @ManyToOne
    @JoinColumn(name = "id_destino", nullable = false)
    private DestinoModelo idDestino;

    @Column(name = "fecha", nullable = false)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fecha;

    @Column(name = "hora_salida", nullable = false)
    private String horaSalida;

    @Column(name = "puestos_disponibles", nullable = false)
    private Integer puestosDisponibles;

    public ViajesModelo() {}

    public Long getIdViaje() { return idViaje; }
    public void setIdViaje(Long idViaje) { this.idViaje = idViaje; }

    public AutomovilModelo getIdAutomovil() { return idAutomovil; }
    public void setIdAutomovil(AutomovilModelo idAutomovil) { this.idAutomovil = idAutomovil; }

    public DestinoModelo getIdDestino() { return idDestino; }
    public void setIdDestino(DestinoModelo idDestino) { this.idDestino = idDestino; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public String getHoraSalida() { return horaSalida; }
    public void setHoraSalida(String horaSalida) { this.horaSalida = horaSalida; }

    public Integer getPuestosDisponibles() { return puestosDisponibles; }
    public void setPuestosDisponibles(Integer puestosDisponibles) { this.puestosDisponibles = puestosDisponibles; }
}