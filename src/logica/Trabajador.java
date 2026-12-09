package logica;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class Trabajador extends Persona {
 private Licencia licencia;

@Override
public boolean puedeTurno(Turno turno){
	boolean puede=false;
	
	 if(turno.getDia().equals("Sabado") || turno.getDia().equals("Domingo")){
		   if(turno.getHorainicio().equals(LocalTime.of(9,0)) && turno.getHoraFin().equals(LocalTime.of(14,0))){
			puede=true;
		   }
			else if(turno.getHorainicio().equals(LocalTime.of(14,0)) && turno.getHoraFin().equals(LocalTime.of(19,0))){
			puede=true;		
			} 
			else{
				puede=false;
			}
		 }
	 else {
		 puede=false;
	 }

 return puede;	
}


public Trabajador(String ci, String nombreApellidos, char sexo,char disponibilidad,Licencia licencia,LocalDate fechaVuelta,String motivo) {
	super(ci, nombreApellidos, sexo, disponibilidad);
	this.licencia=new Licencia(motivo,fechaVuelta);
}

public Licencia getLicencia() {
	return licencia;
}






}
