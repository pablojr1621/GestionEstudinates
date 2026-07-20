// Clase derivada que hereda de Estudiante 
public class EstudianteLicenciatura extends Estudiante {

    private String carrera;

    public EstudianteLicenciatura(String nombre, int edad, double promedio, String carrera) {
        // Llama al constructor de la clase padre
        super(nombre, edad, promedio);
        this.carrera = carrera;
    }

    // Sobrescribe el método de la clase base
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Carrera: " + carrera);
    }
    // Método exclusivo de esta subclase
    public void realizarServicioSocial() {
        System.out.println(nombre + " Esta realizando su servicio social.");
    }
}