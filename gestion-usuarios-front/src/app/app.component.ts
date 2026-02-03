import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule], // Necesario para usar pipes y directivas básicas
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {
  // Inyectamos el cliente HTTP (la herramienta para llamar al exterior)
  private http = inject(HttpClient);

  // Variable para guardar el resultado
  mensajeDesdeJava: string = 'Esperando conexión...';

  // Función que se ejecutará al pulsar el botón
  conectarConBackend() {
    // Llamamos a tu endpoint JSON
    this.http.get<any>('http://localhost:8080/saludo-json')
      .subscribe({
        next: (respuesta) => {
          console.log('Respuesta recibida:', respuesta);
          this.mensajeDesdeJava = respuesta.mensaje; // "Hola desde PRUEBAS"
        },
        error: (err) => {
          console.error('Error al conectar:', err);
          this.mensajeDesdeJava = 'Error: ¿Está el backend encendido?';
        }
      });
  }
}
