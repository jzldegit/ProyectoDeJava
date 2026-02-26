package estadistica;

public class Municipio {
    private String nombre;
    private int poblacion;

    // Constructor
    public Municipio(String nombre, int poblacion) {
        this.nombre = nombre;
        this.poblacion = poblacion;
    }

    // GETs
    public String getNombre()    { return nombre;    }
    public int    getPoblacion() { return poblacion; }

    // SETs
    public void setNombre   (String nombre)    { this.nombre = nombre; }
    public void setPoblacion(int    poblacion) { this.poblacion = poblacion; }
}
