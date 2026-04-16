package actividad6Agus;

public class Estudianteee extends Personaa{
	private int legajo;
	private int año_ingreso;
	private String carrera_cursada;
	private int cant_materias_aprobadas;
	

	public Estudianteee(String nombre, String apellido, String email, int telefono, String direccion, int legajo,
			int año_ingreso, String carrera_cursada, int cant_materias_aprobadas) {
		super(nombre, apellido, email, telefono, direccion);
		this.legajo = legajo;
		this.año_ingreso = año_ingreso;
		this.carrera_cursada = carrera_cursada;
		this.cant_materias_aprobadas = cant_materias_aprobadas;
	}


	public int getLegajo() {
		return legajo;
	}


	public void setLegajo(int legajo) {
		this.legajo = legajo;
	}


	public int getAño_ingreso() {
		return año_ingreso;
	}


	public void setAño_ingreso(int año_ingreso) {
		this.año_ingreso = año_ingreso;
	}


	public String getCarrera_cursada() {
		return carrera_cursada;
	}


	public void setCarrera_cursada(String carrera_cursada) {
		this.carrera_cursada = carrera_cursada;
	}


	public int getCant_materias_aprobadas() {
		return cant_materias_aprobadas;
	}


	public void setCant_materias_aprobadas(int cant_materias_aprobadas) {
		this.cant_materias_aprobadas = cant_materias_aprobadas;
	}
public void mostrardatos () {
	System.out.println("Nombre: "+ getNombre());
	System.out.println("Apellido: "+ getApellido());
	System.out.println("email: "+ getEmail());
	System.out.println("telefono: "+ getTelefono());
	System.out.println("direccion: "+ getDireccion());
	System.out.println("legajo: "+ getLegajo());
	System.out.println("año de ingreso: "+ getAño_ingreso());
	System.out.println("carrera cursada: "+ getCarrera_cursada());
	System.out.println("catidad de materias aprobadas: "+ getCant_materias_aprobadas());
}
	
	
}
