public class Principal {
    
    public static void main(String[] args) {

        // Crear un estudiante de licenciatura
        EstudianteLicenciatura estudiante1 =
                new EstudianteLicenciatura("Juan", 20, 85, "ingeniería en Sistemas");
       
        // Crear un estudiante de posgrado
        EstudiantePosgrado estudiante2 = 
                new EstudiantePosgrado("María", 25, 92, "Inteligencia artificial");
        

        System.out.println("=== ESTUDIANTE DE LICENCIATURA ===");
        estudiante1.mostrarInformacion();
        estudiante1.verificarAprobacion();
        estudiante1.realizarServicioSocial();

        System.out.println();

        System.out.println("=== ESTUDIANTE DE POSGRADO ===");
        estudiante2.mostrarInformacion();
        estudiante2.verificarAprobacion();
        estudiante2.realizarInvestigacion();
    }
}
