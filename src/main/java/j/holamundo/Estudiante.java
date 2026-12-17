package j.holamundo;

public class Estudiante {
    String nombre;
    String apellido;
    int cedula;
    
    public void imprimirCedula(){
        System.out.println("Su cedula: " + cedula);
    }
    public void imprimir(){
        System.out.println("El nombre: " + nombre + " ,su apellido: " + apellido +
                " ,su cedula: " + cedula);
    }
    
}
