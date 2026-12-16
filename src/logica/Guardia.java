package logica;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class Guardia {
	private ArrayList<Dias> dias;
	private int id;
	private String diaInicio;
	private LocalDate fechaInicio;
	private LocalDate fechaFin;
	private ArrayList<String> ausentes;
	private ArrayList<LocalDate> festivos;


	public ArrayList<Dias> getDias() {
		return dias;
	}
	public void setDias(ArrayList<Dias> dias) {
		this.dias = dias;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getDiaInicio() {
		return diaInicio;
	}
	public void setDiaInicio(String diaInicio) {
		this.diaInicio = diaInicio;
	}
	public LocalDate getFechaInicio() {
		return fechaInicio;
	}
	public void setFechaInicio(LocalDate fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	public LocalDate getFechaFin() {
		return fechaFin;
	}
	public void setFechaFin(LocalDate fechaFin) {
		this.fechaFin = fechaFin;
	}
	public ArrayList<String> getAusentes() {
		return ausentes;
	}
	public void setAusentes(ArrayList<String> ausentes) {
		this.ausentes = ausentes;
	}
	public ArrayList<LocalDate> getFestivos() {
		return festivos;
	} 
	public void setFestivos(ArrayList<LocalDate> festivos) {
		this.festivos = festivos;
	}


	public Guardia(int id, String diaInicio,
			LocalDate fechaInicio, LocalDate fechaFin, ArrayList<String> ausentes,
			ArrayList<LocalDate> festivos) {
		this.id = id;
		this.diaInicio = diaInicio;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.ausentes = ausentes;
		this.festivos = festivos;
		dias=new ArrayList<Dias>();

	}

	public void planificarPeriodoLectivo(ArrayList<Persona> personas){
		boolean diaCorrecto=false;
		int i=0,k=0,indice=0;
		int cantTurnos=0,finde=1,maxTurno=0;
		int cantGuardias,menor=1000;
		LocalDate fecha;

		fecha=this.fechaInicio;


		ArrayList<String>semana=new ArrayList<String>(Arrays.asList("Lunes","Martes","Miercoles","Jueves","Viernes","Sabado","Domingo"));
		while(diaCorrecto==false && i<semana.size()){
			if(this.diaInicio.equals(semana.get(i))){
				diaCorrecto=true;    
			}
			else{i++;}
		}

		if(diaCorrecto==true){ 
			ArrayList<Turno>turnos=new ArrayList<Turno>();
			HashMap<Persona,ArrayList<Integer>>equitativo=new HashMap<Persona, ArrayList<Integer>>();
			for(Persona p:personas){
				equitativo.put(p, new ArrayList<Integer>(Arrays.asList(0,0)));
			}

			while(fecha.isBefore(fechaFin)){   
				if(semana.get(i).equals("Sabado")||semana.get(i).equals("Domingo")){
					if(finde%2 != 0){    
						Turno t1=new Turno(1,semana.get(i),9,14,fecha);
						Turno t2=new Turno(1,semana.get(i),14,19,fecha);
						Turno t3=new Turno(1,semana.get(i),20,8,fecha);
						turnos.add(t1);
						turnos.add(t2);
						turnos.add(t3);

					}
					else if(finde%2 == 0){
						Turno t1=new Turno(1,semana.get(i),8,20,fecha);
						Turno t2=new Turno(1,semana.get(i),20,8,fecha);
						turnos.add(t1);
						turnos.add(t2);
					}

				}     
				else{
					Turno t=new Turno(1,semana.get(i),20,8,fecha);
					turnos.add(t);
				}

				if(semana.get(i).equals("Domingo")){
					finde++;
				}


				maxTurno=turnos.size(); 
				cantTurnos=0;
				Dias d= new Dias(fecha);
				dias.add(d);

				if(festivos!=null && festivos.contains(fecha)){
					for(;cantTurnos<maxTurno;cantTurnos++){
						k=0;
						menor=1000;
						for(Persona p :personas){
							if(p.puedeTurno(turnos.get(cantTurnos)) && p.getDisponibilidad() && ausentes!=null && !ausentes.contains(p.getCi())){
								cantGuardias=equitativo.get(p).get(1);
								if(menor>cantGuardias){
									indice=k;
									menor=cantGuardias;
								}
								else if(menor==cantGuardias){
									indice=k;
								}
							}
							k++;
						}
						d.setTurno(turnos.get(cantTurnos), personas.get(indice));
						personas.get(indice).getTurnos().add(turnos.get(cantTurnos));
						equitativo.get(personas.get(indice)).set(1, equitativo.get(personas.get(indice)).get(1)+1);
					}
				}

				else{
					for(;cantTurnos<maxTurno;cantTurnos++){
						k=0;
						menor=1000;
						for(Persona p :personas){
							if(p.puedeTurno(turnos.get(cantTurnos)) && p.getDisponibilidad() && !ausentes.contains(p.getCi())){
								cantGuardias=equitativo.get(p).get(0);
								if(menor>cantGuardias){
									indice=k;
									menor=cantGuardias;
								}
								else if(menor==cantGuardias){
									indice=k;
								}
							}
							k++;
						}
						d.setTurno(turnos.get(cantTurnos), personas.get(indice));
						personas.get(indice).getTurnos().add(turnos.get(cantTurnos));
						equitativo.get(personas.get(indice)).set(0, equitativo.get(personas.get(indice)).get(0)+1);
					}

				}

				fecha=fecha.plusDays(1);

				turnos.clear();
				if(i==6){
					i=0;
				}
				else{
					i++;
				}

			}
		}

	}

	public HashMap<LocalDate,ArrayList<Persona>> obtenerListaPropuesta(HashMap<LocalDate,ArrayList<String>>prop,ArrayList<Persona>personas) {
		HashMap<LocalDate,ArrayList<Persona>>propuestas =new HashMap<LocalDate,ArrayList<Persona>>();
		boolean encontrado=false;
		int i=0;
		
		        for(LocalDate l: prop.keySet()){
		        	ArrayList<String>carnets=prop.get(l);
		        	ArrayList<Persona>lista=new ArrayList<Persona>();
		        	for(String s: carnets){
		        		encontrado=false;
		        	    i=0;
		        	 while(i<personas.size() && !encontrado){
		        		if(personas.get(i).getCi().equals(s)){
		        			encontrado=true;
		        			lista.add(personas.get(i));
		        		}
		        		else{i++;}
		        	 }
		        	}
		        	propuestas.put(l, lista);
		        }
		
		
		return propuestas;
	}


	public void planificarPeriodoReceso(HashMap<LocalDate,ArrayList<Persona>> propuestas,ArrayList<Persona>personas) {
		boolean diaCorrecto=false;
		int i=0,k=0,indice=0;
		int cantTurnos=0,maxTurno=0;
		int menor=1000;
		LocalDate fecha;

		fecha=this.fechaInicio;


		ArrayList<String>semana=new ArrayList<String>(Arrays.asList("Sabado","Domingo"));
		while(diaCorrecto==false && i<semana.size()){
			if(this.diaInicio.equals(semana.get(i))){
				diaCorrecto=true;    
			}
			else{i++;}
		}

		if(diaCorrecto==true){ 
			ArrayList<Turno>turnos=new ArrayList<Turno>();
			HashMap<Persona,ArrayList<Integer>>equitativo=new HashMap<Persona, ArrayList<Integer>>();
			for(Persona p:personas){
				if(p instanceof Trabajador){
					equitativo.put(p, new ArrayList<Integer>(Arrays.asList(0,0,indice)));
				}
				indice++;
			}

			while(fecha.isBefore(fechaFin)){
				Turno t1=new Turno(1,semana.get(i),9,14,fecha);
				Turno t2=new Turno(1,semana.get(i),14,19,fecha);
				turnos.add(t1);
				turnos.add(t2);

				maxTurno=turnos.size(); 
				cantTurnos=0;
				Dias d= new Dias(fecha);
				dias.add(d);

				if(festivos!=null && festivos.contains(fecha)){
					for(;cantTurnos<maxTurno;cantTurnos++){
						k=0;
						menor=1000;

						for(Persona p :propuestas.get(fecha)){
							if(equitativo.get(p).get(1)<menor){
								menor=equitativo.get(p).get(1);
								k=equitativo.get(p).get(2);
							}
						}
						d.setTurno(turnos.get(cantTurnos), personas.get(k));
						personas.get(k).turnos.add(turnos.get(cantTurnos));
						equitativo.get(personas.get(k)).set(1, equitativo.get(personas.get(k)).get(1)+1);
					}
				}

				else{
					for(;cantTurnos<maxTurno;cantTurnos++){
						k=0;
						menor=1000;

						for(Persona p :propuestas.get(fecha)){
							if(equitativo.get(p).get(0)<menor){
								menor=equitativo.get(p).get(0);
								k=equitativo.get(p).get(2);
							}
						}
						d.setTurno(turnos.get(cantTurnos), personas.get(k));
						personas.get(k).turnos.add(turnos.get(cantTurnos));
						equitativo.get(personas.get(k)).set(0, equitativo.get(personas.get(k)).get(0)+1);
					} 
				}

				if(semana.get(i).equals("Sabado")){
					fecha=fecha.plusDays(1);
				}
				else{fecha=fecha.plusDays(6);}

				turnos.clear();
				if(i==1){
					i=0;
				}
				else{
					i++;
				}
			}
		}	


	}




}





