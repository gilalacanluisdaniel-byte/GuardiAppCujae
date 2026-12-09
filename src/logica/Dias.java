package logica;

import java.time.LocalDate;
import java.util.HashMap;

public class Dias {
	 private LocalDate fecha; 
	 private HashMap <Turno,Persona> planificacion;
	 
	 
	public LocalDate getFecha() {
		return fecha;
	}
	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}
	public HashMap<Turno, Persona> getPlanificacion() {
		return planificacion;
	}


	public Dias(LocalDate fecha) {
		setFecha(fecha);
		planificacion = new HashMap<Turno,Persona>();	
	}
	 
	public void setTurno(Turno turno,Persona persona){
		planificacion.put(turno, persona);
	}

	}