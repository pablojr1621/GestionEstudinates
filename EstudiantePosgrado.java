// Clase derivada que hereda de Estudiante
public class EstudiantePosgrado extends Estudiante {

    private String lineaInvestigacion;

    public EstudiantePosgrado(String nombre, int edad, double promedio, String lineaInvestigacion) {
        super(nombre, edad, promedio);
        this.lineaInvestigacion = lineaInvestigacion;
    }

    // sobrescribe el método
    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println("Línea de investigación: " + lineaInvestigacion);
    }

    // Método exclusivo
    public void realizarInvestigacion() {
        System.out.println(nombre + " Desarrolla investigación en " + lineaInvestigacion + ".");
    }
}