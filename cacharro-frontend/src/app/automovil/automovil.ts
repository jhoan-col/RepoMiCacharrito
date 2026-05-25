import { Component, OnInit, inject, PLATFORM_ID, ChangeDetectorRef } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Automovil } from '../entidades/automovil';
import { AutomovilService } from '../servicios/automovil';

@Component({
  selector: 'app-automovil',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './automovil.html',
  styleUrl: './automovil.css'
})
export class AutomovilComponent implements OnInit {

  automoviles: Automovil[] = [];
  modoEdicion = false;
  idEditando = 0;
  formulario: FormGroup;

  private detector = inject(PLATFORM_ID);
  private cdr = inject(ChangeDetectorRef);

  constructor(private servicio: AutomovilService, private fb: FormBuilder) {
    this.formulario = this.fb.group({
      idAutomovil:     [0, Validators.required],
      numeroAutomovil: ['', Validators.required],
      capacidad:       [0, [Validators.required, Validators.min(1)]]
    });
  }

  ngOnInit(): void {
    if (isPlatformBrowser(this.detector)) {
      this.listar();
    }
  }

  listar(): void {
    this.servicio.listarTodo().subscribe(data => {
      this.automoviles = data;
      this.cdr.detectChanges();
    });
  }

  guardar(): void {
    if (this.formulario.invalid) return;
    const datos: Automovil = this.formulario.value;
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

  editar(a: Automovil): void {
    this.modoEdicion = true;
    this.idEditando = a.idAutomovil;
    this.formulario.patchValue(a);
    this.formulario.get('idAutomovil')?.disable();
  }

  eliminar(idAutomovil: number): void {
    this.servicio.eliminar(idAutomovil).subscribe(() => this.listar());
  }

  cancelar(): void {
    this.modoEdicion = false;
    this.idEditando = 0;
    this.formulario.reset({ idAutomovil: 0, capacidad: 0 });
    this.formulario.get('idAutomovil')?.enable();
  }
}