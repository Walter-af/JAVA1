package j.holamundo;

public class HolaMundo {

    public static void main(String[] args) {
        
        Estudiante a1 = new Estudiante();
        a1.nombre = "Mario";
        a1.apellido = "Palma";
        a1.cedula = 12345;
        
        a1.imprimir();
        
        Estudiante a2 = new Estudiante();
        a2.nombre = "Juan";
        a2.apellido = "Torres";
        a2.cedula = 89876;
        
        a2.imprimir();
        
        Estudiante a3 = new Estudiante();
        a2.nombre = "Luka";
        a2.apellido = "Clavijo";
        a2.cedula = 54543;
        
        a3.imprimir();
        
        Maestro m1 = new Maestro();
        m1.nombre = "Alicia";
        m1.telefono = "09999999";
    }
}
