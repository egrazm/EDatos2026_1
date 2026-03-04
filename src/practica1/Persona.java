package practica1;

/**
 * TDA Persona
 * @author egrazm
 */
public class Persona {

    protected int ci;
    protected String nombre;
    protected byte edad;
    protected int telefono;

    public Persona() {
        this.ci = 0;
        this.nombre = "NN";
        this.edad = 0;
        this.telefono = 0;
    }

    public Persona(int ci, String nombre, byte edad) {
        this.ci = ci;
        this.nombre = nombre;
        this.edad = edad;
    }

    public Persona(int ci, String nombre, byte edad, int telefono) {
        this.ci = ci;
        this.nombre = nombre;
        this.edad = edad;
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "Persona{" + 
               "ci=" + ci + 
               ", nombre=" + nombre + 
               ", edad=" + edad + 
               ", telefono=" + telefono + 
               '}';
    }
}