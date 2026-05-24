export class Administrador {
  idAdministrador: number;
  usuario: string;
  contrasena: string;

  constructor() {
    this.idAdministrador = 0;
    this.usuario = '';
    this.contrasena = '';
  }

  guardarAdministrador() {
    console.log('Administrador guardado:', {
      idAdministrador: this.idAdministrador,
      usuario: this.usuario,
      contrasena: this.contrasena
    });
  }
}