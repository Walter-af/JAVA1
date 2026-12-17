package j.holamundo;

public class Estudiante {
    String nombre;
    String apellido;
    int cedula;
    
    Estudiante(){
        
    }
    Estudiante (String nombre,String apellido){
        
    }
    
    public void imprimirCedula(){
        System.out.println("Su cedula: " + cedula);
    }
    public void imprimir(){
        System.out.println("El nombre: " + nombre + " ,su apellido: " + apellido +
                " ,su cedula: " + cedula);
    }
    
}
