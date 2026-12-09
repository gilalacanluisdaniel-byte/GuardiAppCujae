package logica;

import java.time.LocalDate;

public class Licencia {
 private String motivo;
 private LocalDate fechaVuelta;
 
public String getMotivo() {
	return motivo;
}
public void setMotivo(String motivo) {
  if(motivo != null && !motivo.isEmpty()){
	  String mayus=motivo.toUpperCase();
   if(mayus.equals("LICENCIA")|| mayus.equals("EXTRANJERO") || mayus.equals("PROVINCIA")|| mayus.equals("NINGUNO")){
	 this.motivo = motivo;
   }
   else{
	   throw new IllegalArgumentException("Debe ingresar como motivo licencia,extranjero o provincia");
   }
  }
  else{
	  throw new IllegalArgumentException("Debe ingresar un motivo");
  }
}
public LocalDate getFechaVuelta() {
	return fechaVuelta;
}
public void setFechaVuelta(LocalDate fechaVuelta) {
	this.fechaVuelta = fechaVuelta;
}
public Licencia(String motivo, LocalDate fechaVuelta) {
	setMotivo(motivo);
	setFechaVuelta(fechaVuelta);
}
 


 
}
