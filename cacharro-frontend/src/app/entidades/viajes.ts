export class Viajes {
    idViaje: number;
    idAutomovil: any;
    idDestino: any;
    fecha: string;
    horaSalida: string;
    puestosDisponibles: number;

    constructor() {
        this.idViaje = 0;
        this.idAutomovil = null;
        this.idDestino = null;
        this.fecha = '';
        this.horaSalida = '';
        this.puestosDisponibles = 0;
    }
}