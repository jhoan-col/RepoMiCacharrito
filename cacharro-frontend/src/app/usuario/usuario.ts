import { Component, OnInit, inject, PLATFORM_ID, ChangeDetectorRef } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Usuario } from '../entidades/usuario';
import { UsuarioService } from '../servicios/usuario';

@Component({
  selector: 'app-usuario',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './usuario.html',
  styleUrl: './usuario.css'
})
export class UsuarioComponent implements OnInit {

  usuarios: Usuario[] = [];
  modoEdicion = false;
  idEditando = 0;
  formulario: FormGroup;

  private detector = inject(PLATFORM_ID);
  private cdr = inject(ChangeDetectorRef);

  constructor(private servicio: UsuarioService, private fb: FormBuilder) {
    this.formulario = this.fb.group({
      idUsuario:       [0, Validators.required],
      cedula:          ['', [Validators.required, Validators.pattern('^[0-9]+$')]],
      nombre:          ['', Validators.required],
      apellidos:       ['', Validators.required],
      telefono:        ['', [Validators.required, Validators.pattern('^[0-9]+$')]],
      fechaNacimiento: ['', Validators.required]
    });
  }

  ngOnInit(): void {
    if (isPlatformBrowser(this.detector)) {
      this.listar();
    }
  }

  listar(): void {
    this.servicio.listarTodo().subscribe(data => {
      this.usuarios = data;
      this.cdr.detectChanges();
    });
  }

  guardar(): void {
    if (this.formulario.invalid) return;
    const datos: Usuario = this.formulario.value;
    if (this.modoEdicion) {
      this.servicio.actualizar(this.idEditando, datos).subscribe(() => {
        this.listar();
        this.cancelar();
      });
    } else {
      this.servicio.guardar(datos).subscribe(() => {
        this.listar();
        this.cancelar();
      });
    }
  }

  editar(u: Usuario): void {
    this.modoEdicion = true;
    this.idEditando = u.idUsuario;
    this.formulario.patchValue(u);
    this.formulario.get('idUsuario')?.disable();
  }

  eliminar(idUsuario: number): void {
    this.servicio.eliminar(idUsuario).subscribe(() => this.listar());
  }

  cancelar(): void {
    this.modoEdicion = false;
    this.idEditando = 0;
    this.formulario.reset({ idUsuario: 0 });
    this.formulario.get('idUsuario')?.enable();
  }
}