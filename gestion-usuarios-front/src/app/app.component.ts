import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule], // Necesario para usar pipes y directivas básicas
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {
  // --- INYECCIONES ---
  private http = inject(HttpClient);

  // --- VARIABLES ---
  mensajeDesdeJava: string = 'Esperando conexión...';

  // Variables para el formulario
  nombreUsuario: string = '';
  respuestaServidor: any = null;

  // --- FUNCIONES ---

  // Función 1: GET (Pedir saludo)
  conectarConBackend() {
    this.http.get<any>('http://localhost:8080/saludo-json')
      .subscribe({
        next: (respuesta) => {
          console.log('Respuesta recibida:', respuesta);
          this.mensajeDesdeJava = respuesta.mensaje;
        },
        error: (err) => {
          console.error('Error al conectar:', err);
          this.mensajeDesdeJava = 'Error: ¿Está el backend encendido?';
        }
      }); //
  } //

  // Función 2: POST (Enviar usuario)
  enviarDatos() {
    const cuerpo = { nombre: this.nombreUsuario, email: 'test@ejemplo.com' };

    this.http.post<any>('http://localhost:8080/crear-usuario', cuerpo)
      .subscribe({
        next: (resp) => {
          console.log('Usuario creado:', resp);
          this.respuestaServidor = resp;
        },
        error: (e) => console.error(e)
      });
  }

}
