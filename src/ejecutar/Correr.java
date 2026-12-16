

package ejecutar;

import java.awt.EventQueue;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;

import interfaz.Principal;
import logica.Persona;
import logica.Estudiante;
import logica.Trabajador;
import logica.Sistema;


public class Correr {

 public static void main(String[] args) {
  EventQueue.invokeLater(new Runnable() {
   public void run() {
    try {
     Sistema sistema = Sistema.getSistema();
     cargarDatos(sistema);
     Principal frame = new Principal(sistema);
     frame.setVisible(true);
    } catch (Exception e) {
     e.printStackTrace();
    }
   }
  });
 }
 // Ci
 private static void cargarDatos(Sistema s) {
  LocalDate vuelta = LocalDate.of(2026, 11, 1);
  // Trabajadores
  s.agregarPersona(new Trabajador("80081200244", "Alejandro Vargas Rodríguez", 'M','S', null, vuelta, "Ninguno"));
  s.agregarPersona(new Trabajador("87012300213", "Laura González Torres", 'F', 'S', null, LocalDate.of(2026, 11, 22), "EXTRANJERO"));
  s.agregarPersona(new Trabajador("84011100262", "Daniel Castro Herrera", 'M','S', null, vuelta, "Ninguno"));
  s.agregarPersona(new Trabajador("90060300251", "Valentina Castro Sánchez", 'F', 'S', null, vuelta, "Ninguno"));
  // Estudiantes 
  s.agregarPersona(new Estudiante("05031266424", "Carlos Fernández López", 'M', 'S'));
  s.agregarPersona(new Estudiante("06112566428", "Pedro Pablo Chevalier", 'M', 'S'));
  s.agregarPersona(new Estudiante("05060566413", "María Rodríguez Santos", 'F', 'S'));
  s.agregarPersona(new Estudiante("07092266451", "Sofía Herrera Pérez", 'F', 'S'));
  // Guardia de ejemplo (id 1) para probar los reportes 1 y 2
  try {
   ArrayList<String> ausentes = new ArrayList<String>(Arrays.asList("04030279524","05111560821"));
   ArrayList<LocalDate> festivos = new ArrayList<LocalDate>();
   festivos.add(LocalDate.of(2026, 11, 7));
   festivos.add(LocalDate.of(2026, 11, 21));
   s.planificarGuardia(1, "Lectivo","Lunes", LocalDate.of(2026, 11, 1), 
     LocalDate.of(2026, 11, 30), ausentes, festivos,null);
  } catch (Exception e) {
   System.out.println("No se pudo planificar la guardia de ejemplo: " + e.getMessage());
   e.printStackTrace();
  }
 }
}
