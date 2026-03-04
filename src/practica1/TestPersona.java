package practica1;

public class TestPersona {

    public static void main(String[] args) {

        Persona p = new Persona();

        System.out.println(p); // imprime referencia (todavía no hay toString)
        System.out.println(p.ci + " " + p.nombre);

        p.ci = 1233445;
        p.nombre = "Juji";

        System.out.println(p.ci + " " + p.nombre);

        Persona p2 = new Persona(33234, "Juana", (byte) 50);
        System.out.println(p2);
        
        Persona p3 = new Persona(5218088, "Elias", (byte)25, 342342);

        System.out.println(p3.toString());
    }
}