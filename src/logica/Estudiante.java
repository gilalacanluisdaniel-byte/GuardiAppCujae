package logica;

import java.util.ArrayList;
import java.time.LocalTime;

public class Estudiante extends Persona {
	protected boolean debeGuardia;
		

	public boolean isDebeGuardia() {
		return this.debeGuardia;
	}

	public void setDebeGuardia(boolean debeGuardia) {
		this.debeGuardia = debeGuardia;
	}

	public Estudiante(String ci, String nombreApellidos, char sexo,char disponibilidad) {
		super(ci, nombreApellidos, sexo, disponibilidad);

	}

	@Override
	public boolean puedeTurno(Turno turno) {
	 boolean puede=false;
	 
	  if(this.sexo=='M'){
		if(turno.getHorainicio().equals(LocalTime.of(20,0)) && turno.getHoraFin().equals(LocalTime.of(8,0))){
		  puede=true;
		}
		else{
			puede=false;
		}
	  }
	  else{
		 if(turno.getDia().equals("Sabado") || turno.getDia().equals("Domingo")){
		   if(turno.getHorainicio().equals(LocalTime.of(8,0)) && turno.getHoraFin().equals(LocalTime.of(20,0))){
			puede=true;
		   }
			else{
				puede=false;
			} 
		 }
		 else{
			 puede=false;
		 }
	  }
	 return puede;	
	}
	


}
