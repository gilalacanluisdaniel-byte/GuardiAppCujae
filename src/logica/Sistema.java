package logica;

import java.util.ArrayList;
import java.time.LocalDate;
import java.util.HashMap;

import logica.Estudiante;

public class Sistema {
	private static Sistema sistema;
	private ArrayList<Persona> personas;
	private ArrayList<Guardia> guardias;
    

	private Sistema() {
        personas=new ArrayList<Persona>();
        guardias=new ArrayList<Guardia>();
	} 
	
	public static Sistema getSistema(){
		if(sistema==null){
			sistema= new Sistema();
		}
		  return sistema;
	}
	
	// En Sistema.java
	public ArrayList<Persona> getPersonas() {
		return this.personas;
	}
	public void agregarPersona(Persona p) {
		this.personas.add(p);
	}

	// Método principal
	public void planificarGuardia(int id,String tipo,String diaInicio,LocalDate fechaI, LocalDate fechaf,ArrayList<String>ausentes,ArrayList<LocalDate>festivos,HashMap<LocalDate,ArrayList<String>>propuestas){
		HashMap<LocalDate,ArrayList<Persona>>listado =new HashMap<LocalDate,ArrayList<Persona>>();
		

		if(tipo.equals("Lectivo")){
			for(Persona p:personas){
				if(ausentes.contains(p.getCi())){
				  if(p instanceof Estudiante){
					 Estudiante e = (Estudiante)p;
					 e.setDebeGuardia(true);
				  }
				}
			}
			Guardia l = new Guardia(id,diaInicio,fechaI,fechaf,ausentes,festivos);
			l.planificarPeriodoLectivo(personas);
			guardias.add(l);
		}
		else{
			Guardia r = new Guardia(id,diaInicio,fechaI,fechaf,ausentes,festivos);
			listado=r.obtenerListaPropuesta(propuestas,personas);
			r.planificarPeriodoReceso(listado,personas);
			guardias.add(r);
		}
		for(Persona p:personas){
			if(p instanceof Trabajador){
			  Trabajador t=(Trabajador)p;
			  if(t.getLicencia().getFechaVuelta().isAfter(fechaI) && t.getLicencia().getFechaVuelta().isBefore(fechaf)){
				  t.setDisponibilidad('S');
			  }
			}
		}


	}
	//Método para ver si una persona puede realizar la guardia dada
	public boolean horarioPosible(String tipo,Turno horario){
		boolean puede=false,encontrado=false;
		int i=0;

		if(tipo=="Trabajador"){
			while(i<personas.size() && !encontrado){
				if(personas.get(i) instanceof Trabajador){
					puede=personas.get(i).puedeTurno(horario);
					encontrado=true;
				}
				else{i++;}
			}
		}
		else{
			while(i<personas.size() && !encontrado){
				if(personas.get(i) instanceof Estudiante){
					puede=personas.get(i).puedeTurno(horario); 
					encontrado=true;
				}
				else{i++;}
			}
		}
		return puede; 
	}


	//Reportes
	public ArrayList<Trabajador> entrarFinMes(){
		ArrayList<Trabajador> finalistas = new ArrayList<Trabajador>();

		for(Persona p :personas){
			if(p instanceof Trabajador){
				if(p.getDisponibilidad()==true){
					Trabajador t =(Trabajador)p;
					if(t.getLicencia()!=null && t.getLicencia().getFechaVuelta()!=null){
						if(t.getLicencia().getFechaVuelta().getDayOfMonth()>19){
							finalistas.add(t);
						}
					}
				}
			}
		}
		return finalistas;
	}


	public ArrayList<Estudiante> masGuardiaDia(String dia){
		int mayor=-1;
		int cantGuardias=0;
		ArrayList<Estudiante> mas=new ArrayList<Estudiante>();

		for(Persona p: personas){
			if(p instanceof Estudiante){
				cantGuardias=0;
				Estudiante e=(Estudiante) p;
				for(Turno t: e.turnos){			 
					if(t.getDia().equals(dia)){
						cantGuardias++;
					}
				}	 
				if(cantGuardias>0){
					if(cantGuardias>mayor){
						mas.clear();
						mas.add(e);
						mayor=cantGuardias;
					}
					else if(cantGuardias == mayor){
						mas.add(e); 
					}
				}
			}
		}

		return mas;
	}

	public ArrayList<Estudiante> mujeresGuardiaSabado(int id){
		ArrayList<Estudiante> mujeres =new ArrayList<Estudiante>();
		int i=0;
		boolean encontrado=false; 
		while(i<guardias.size()&& !encontrado){
			if(guardias.get(i).getId()==id){
				encontrado=true;
				if(guardias.get(i).getDias()!=null){
					for(Dias d: guardias.get(i).getDias()){
						if(d.getFecha().getDayOfWeek().getValue()==6){
							for(Persona p: d.getPlanificacion().values()){
								if(p instanceof Estudiante){
									Estudiante e =(Estudiante)p;
									if(e.getSexo()=='F' && !mujeres.contains(e)){

										mujeres.add(e);
									}
								}
							}
						}
					}
				}
			}
			else{i++;}
		}


		return mujeres;
	}

	public ArrayList<Estudiante> estudiantesDosFestivos(int id){
		ArrayList<Estudiante> estud =new ArrayList<Estudiante>();
		int contador;
		int i=0;
		boolean encontrado=false;
		Guardia s=null;

		while(i<guardias.size()&& !encontrado){
			if(guardias.get(i).getId()==id){
				s=guardias.get(i);
				encontrado=true;
			}
			else{i++;}
		}

		for(Persona p: personas){
			if(p instanceof Estudiante){
				Estudiante e = (Estudiante)p;
				contador=0;
				if(guardias.get(i).getDias()!=null){
					for(Dias d: s.getDias()){
						if(s.getFestivos().contains(d.getFecha())){
							for(Persona h:d.getPlanificacion().values()){
								if(e.getCi()==h.getCi()){
									contador++;
								}
							}
						}
					} 
				}
				if(contador==2){
					estud.add(e);
				}
			}
		}



		return estud;	 
	}



}
