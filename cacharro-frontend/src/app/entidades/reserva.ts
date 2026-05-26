export class Reserva {
    idReserva: number;
    idUsuario: any;
    idAdministrador: any;
    idViaje: any;
    estado: string;
    totalPagar: number;
    fechaReserva: string;
    numeroPuesto: number;

    constructor() {
        this.idReserva = 0;
        this.idUsuario = null;
        this.idAdministrador = null;
        this.idViaje = null;
        this.estado = '';
        this.totalPagar = 0;
        this.fechaReserva = '';
        this.numeroPuesto = 0;
    }
}