package estadistica;
import java.util.Arrays;

public class Provincia {
    // Atributos
    private String nombre;
    private Municipio [] municipios;
    
    // Constructor
    public Provincia (String nombre) {
        this.nombre = nombre;
        this.municipios = new Municipio [0];
    }
    
    /**
     * Permite añadir un municipio a la provincia, con el nombre y la población
     * indicada en los parámetros
     * @param nombre Nombre del municipio
     * @param poblacion Número de habitantes del municipio
     */
    public void agregaMunicipio (String nombre, int poblacion) {
        municipios = Arrays.copyOf(municipios, municipios.length+1);
        municipios [municipios.length-1] = new Municipio (nombre, poblacion);
    }
    
    /**
     * Devuelve un String con toda la información de la instancia
     * @return String con el nombre de la provincia, los nombres de los municipios y su población.
     */
    public String muestraContenido () {
        String salida = "";
        salida += "Provincia   : " + this.nombre + "\n";
        salida += "Municipios   : \n";
        for(Municipio m:this.municipios){
            salida += "\t" + "+ " + m.getNombre() + " (" + m.getPoblacion() + " habitantes)" + "\n";
        }
        
        return salida;
    }

    /**
     * Calcula la suma de población de todos los municipios de la provincia. 
     * @return Suma de todas las poblaciones
     */
    public int poblacionTotal () {
        int suma = 0;
        for(Municipio m:this.municipios){
            suma += m.getPoblacion();
        }
        
        return suma;
    }
    
    /**
     * Devuelve la población del municipio indicado en los parámetros
     * @param nombreMunicipio Nombre del municipio a buscar
     * @return Población del municipio. Si no se encuentra, devuelve -1.
     */
    public int consultaPoblacionMunicipio (String nombreMunicipio) {
        for(Municipio m:this.municipios){
            if(m.getNombre().equalsIgnoreCase(nombreMunicipio)){
                return m.getPoblacion();
            } 
        }
        
        return -1;
    }
    
    /**
     * Permite hacer la búsqueda de un municipio en función del criterio seleccionado
     * @param crit MayorNumeroHabitantes, MenorNumeroHabitantes o NombreMasLargo
     * @return Objeto de clase "Municipio" con el elemento buscado.
     */
    public Municipio busquedaSegunCriterio (Criterio crit) {
        Municipio [] aux;
        aux= new Municipio [1];
        aux[0]=this.municipios[0];
        switch(crit){
            case Criterio.MAYORNUMEROHABITANTES:
                for(Municipio m:this.municipios){
                    if(aux[0].getPoblacion()<m.getPoblacion()){
                        aux[0]=m;
                    }
                }
                
                return aux[0];
                
            case Criterio.NOMBREMASLARGO:
                for(Municipio m:this.municipios){
                    if(aux[0].getNombre().length()<m.getNombre().length()){
                        aux[0]=m;
                    }
                }
                
                return aux[0];
                
            case Criterio.MENORNUMEROHABITANTES:
                for(Municipio m:this.municipios){
                    if(aux[0].getPoblacion()>m.getPoblacion()){
                        aux[0]=m;
                    }
                }
                
                return aux[0];
                
            default:
                return aux[0];
        }
    }
    
    /**
     * Devuelve una tabla con los nombres de los municipios cuya población
     * es mayor a los indicados en el parámetro. 
     * @param poblacionMinima
     * @return Array de tipo String con los nombres de los municipios.
     */
    public String [] poblacionesConMasHabitantes (int poblacionMinima) {
        String [] tablaNom;
        tablaNom  = new String [0];
        
        for(Municipio m:this.municipios){
            if(m.getPoblacion()>poblacionMinima){
                tablaNom=Arrays.copyOf(tablaNom, tablaNom.length+1);
                tablaNom[tablaNom.length-1]=m.getNombre();
            }
        }
        
        return tablaNom;
    }
    
    /**
     * Devuelve los Municipios cuyo nombre contiene el String indicado en
     * el parámetro, sin tener en cuenta mayúsculas/minúsculas.
     * @param fragmentoNombre String con el fragmento buscado.
     * @return Objeto de Provincia, con los Municipios cuyo nombre incluye fragmentoNonbre. 
     */
    public Provincia subProvincia (String fragmentoNombre) {
        Provincia provinciaNueva;
        provinciaNueva = new Provincia ("Municipios de " + this.nombre + " con nombre " + fragmentoNombre);
        for(Municipio m:this.municipios){
            if(m.getNombre().toLowerCase().contains(fragmentoNombre.toLowerCase())){
                provinciaNueva.agregaMunicipio(m.getNombre(), m.getPoblacion());
            }
        }
        
        return provinciaNueva;
    }
}
