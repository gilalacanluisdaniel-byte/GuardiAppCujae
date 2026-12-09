package logica;
import java.time.LocalDate;
import java.util.ArrayList;
import java.time.DateTimeException;

public abstract class Persona {
	protected String ci;
	protected String nombreApellidos;
	protected char sexo;
	protected boolean disponibilidad;
	protected ArrayList<Turno> turnos;
	
	
	

	public Persona(String ci, String nombreApellidos, char sexo,char disponibilidad) {
		setNombreApellidos(nombreApellidos);
		setSexo(sexo);
		setCi(ci);
		setDisponibilidad(disponibilidad);
		turnos=new ArrayList<Turno>();
	}

	public String getCi() {
		return ci;
	}
	
	public void setCi(String ci) {
		LocalDate fecha;
		int anio,mes,dia;

		if(ci!=null && !ci.isEmpty()){
			if(ci.matches("\\d+")){
				if(ci.length()== 11){
					anio=((ci.charAt(0)-'0')*10)+ (ci.charAt(1)-'0');
					if(ci.charAt(6)!='9'){
						if(ci.charAt(6)-'0'<='5'){
							anio+=1900;
						}
						else{
							anio+=2000;
						}
						mes=((ci.charAt(2)-'0')*10)+ (ci.charAt(3)-'0');
						dia=((ci.charAt(4)-'0')*10)+ (ci.charAt(5)-'0');
						try{
							fecha=LocalDate.of(anio, mes, dia);

						}catch(DateTimeException a){   
						}
						if(this.sexo=='M'){
							if((ci.charAt(9)-'0') %2 ==0){
								this.ci=ci;
							}
							else{

							}
						}
						else{
							if((ci.charAt(9)-'0') %2 !=0){
								this.ci=ci;
							}
							else{

							}
						}

					} 
				}

			}
			else{

			}

		}	
		else{

		}
	}

	public String getNombreApellidos() {
		return nombreApellidos;
	}
	public void setNombreApellidos(String nombreApellidos) {
		if(nombreApellidos != null && !nombreApellidos.isEmpty()){
			this.nombreApellidos = nombreApellidos;
		}
	}
	public char getSexo() {
		return sexo;
	}
	public void setSexo(char sexo) {
		char mayus=Character.toUpperCase(sexo);
		if(mayus=='M'|| mayus=='F'){
			this.sexo = sexo;
		}
		else{
			throw new IllegalArgumentException("");
		}
	}
	
	public boolean getDisponibilidad() {
		return disponibilidad;
	}
	public void setDisponibilidad(char disponibilidad) {
	   if(disponibilidad=='S' ){
		this.disponibilidad = true;
	   }
	   else if(disponibilidad=='N'){
		this.disponibilidad = true;   
	   }
	   else{
		   throw new IllegalArgumentException("Debe poner S o N");
	   }
	}
	
	public ArrayList<Turno> getTurnos() {
		return turnos;
	}
	public abstract boolean puedeTurno(Turno turno);



	


}
