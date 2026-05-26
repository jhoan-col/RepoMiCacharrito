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
@Table(name = "reserva")
public class ReservaModelo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reserva")
    private Long idReserva;

    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private UsuarioModelo idUsuario;

    @ManyToOne
    @JoinColumn(name = "id_administrador", nullable = false)
    private AdministradorModelo idAdministrador;

    @ManyToOne
    @JoinColumn(name = "id_viaje", nullable = false)
    private ViajesModelo idViaje;

    @Column(name = "estado", length = 20, nullable = false)
    private String estado;

    @Column(name = "total_pagar", nullable = false)
    private double totalPagar;

    @Column(name = "fecha_reserva", nullable = false)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaReserva;

    @Column(name = "numero_puesto", nullable = false)
    private int numeroPuesto;

    public ReservaModelo() {}

    public Long getIdReserva() { return idReserva; }
    public void setIdReserva(Long idReserva) { this.idReserva = idReserva; }

    public UsuarioModelo getIdUsuario() { return idUsuario; }
    public void setIdUsuario(UsuarioModelo idUsuario) { this.idUsuario = idUsuario; }

    public AdministradorModelo getIdAdministrador() { return idAdministrador; }
    public void setIdAdministrador(AdministradorModelo idAdministrador) { this.idAdministrador = idAdministrador; }

    public ViajesModelo getIdViaje() { return idViaje; }
    public void setIdViaje(ViajesModelo idViaje) { this.idViaje = idViaje; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public double getTotalPagar() { return totalPagar; }
    public void setTotalPagar(double totalPagar) { this.totalPagar = totalPagar; }

    public LocalDate getFechaReserva() { return fechaReserva; }
    public void setFechaReserva(LocalDate fechaReserva) { this.fechaReserva = fechaReserva; }

    public int getNumeroPuesto() { return numeroPuesto; }
    public void setNumeroPuesto(int numeroPuesto) { this.numeroPuesto = numeroPuesto; }
}