package logica;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;

public class Turno {
private int id;
private String dia;
private LocalTime horainicio;
private LocalTime horaFin;
private LocalDate fecha;

public String getDia() {
	return dia;
}
public void setDia(String dia) {
  ArrayList<String> dias = new ArrayList<String>(Arrays.asList("Lunes","Martes","Miercoles","Jueves","Viernes","Sabado","Domingo"));
  boolean encontrado=false;
  int i=0;
    
  while(i<dias.size() && !encontrado){
	if(dia.equals(dias.get(i))){
	 this.dia = dia;
	 encontrado=true;
	}
	else{i++;}
  }
  
}
public LocalTime getHorainicio() {
	return horainicio;
}
public void setHorainicio(int horainicio) {
	this.horainicio = LocalTime.of(horainicio, 0);
}
public LocalTime getHoraFin() {
	return horaFin;
}
public void setHoraFin(int horaFin) {
	this.horaFin = LocalTime.of(horaFin, 0);
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public LocalDate getFecha() {
	return fecha;
}
public void setFecha(LocalDate fecha) {
	this.fecha = fecha;
}
public Turno(int id, String dia, int horainicio, int horaFin,LocalDate fecha) {
	setDia(dia);
	setId(id);
	setHorainicio(horainicio);
	setHoraFin(horaFin);
	setFecha(fecha);
}







}
