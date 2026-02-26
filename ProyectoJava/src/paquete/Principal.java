package paquete;
import estadistica.*;
import java.util.Arrays;

public class Principal {

    public static void main(String[] args) {
        Provincia sevilla = new Provincia ("Sevilla");
        sevilla.agregaMunicipio("Aguadulce", 2107);
        sevilla.agregaMunicipio("Alanís", 1639);
        sevilla.agregaMunicipio("Albaida del Aljarafe", 3221);
        sevilla.agregaMunicipio("Alcalá de Guadaíra", 77718);
        sevilla.agregaMunicipio("Alcalá del Río", 12353);
        sevilla.agregaMunicipio("Alcolea del Río", 3266);
        sevilla.agregaMunicipio("Algámitas", 1260);
        sevilla.agregaMunicipio("Almadén de la Plata", 1329);
        sevilla.agregaMunicipio("Almensilla", 6670);
        sevilla.agregaMunicipio("Arahal", 19558);
        sevilla.agregaMunicipio("Aznalcázar", 4931);
        sevilla.agregaMunicipio("Aznalcóllar", 6106);
        sevilla.agregaMunicipio("Badolatosa", 3074);
        sevilla.agregaMunicipio("Benacazón", 7403);
        sevilla.agregaMunicipio("Bollullos de la Mitación", 11443);
        sevilla.agregaMunicipio("Bormujos", 23086);
        sevilla.agregaMunicipio("Brenes", 12931);
        sevilla.agregaMunicipio("Burguillos", 7505);
        sevilla.agregaMunicipio("Camas", 29191);
        sevilla.agregaMunicipio("Cantillana", 10768);
        sevilla.agregaMunicipio("Cañada Rosal", 3480);
        sevilla.agregaMunicipio("Carmona", 30408);
        sevilla.agregaMunicipio("Carrión de los Céspedes", 2638);
        sevilla.agregaMunicipio("Casariche", 5288);
        sevilla.agregaMunicipio("Castilblanco de los Arroyos", 5191);
        sevilla.agregaMunicipio("Castilleja de Guzmán", 2846);
        sevilla.agregaMunicipio("Castilleja de la Cuesta", 17068);
        sevilla.agregaMunicipio("Castilleja del Campo", 614);
        sevilla.agregaMunicipio("Cazalla de la Sierra", 4637);
        sevilla.agregaMunicipio("Constantina", 5740);
        sevilla.agregaMunicipio("Coria del Río", 31292);
        sevilla.agregaMunicipio("Coripe", 1219);
        sevilla.agregaMunicipio("Dos Hermanas", 142463);
        sevilla.agregaMunicipio("Écija", 39797);
        sevilla.agregaMunicipio("El Castillo de las Guardas", 1505);
        sevilla.agregaMunicipio("El Coronil", 4652);
        sevilla.agregaMunicipio("El Cuervo de Sevilla", 8779);
        sevilla.agregaMunicipio("El Garrobo", 802);
        sevilla.agregaMunicipio("El Madroño", 288);
        sevilla.agregaMunicipio("El Palmar de Troya", 2297);
        sevilla.agregaMunicipio("El Pedroso", 2061);
        sevilla.agregaMunicipio("El Real de la Jara", 1515);
        sevilla.agregaMunicipio("El Ronquillo", 1454);
        sevilla.agregaMunicipio("El Rubio", 3296);
        sevilla.agregaMunicipio("El Saucejo", 4195);
        sevilla.agregaMunicipio("El Viso del Alcor", 19473);
        sevilla.agregaMunicipio("Espartinas", 16574);
        sevilla.agregaMunicipio("Estepa", 12437);
        sevilla.agregaMunicipio("Fuentes de Andalucía", 7250);
        sevilla.agregaMunicipio("Gelves", 10558);
        sevilla.agregaMunicipio("Gerena", 7968);
        sevilla.agregaMunicipio("Gilena", 3655);
        sevilla.agregaMunicipio("Gines", 13660);
        sevilla.agregaMunicipio("Guadalcanal", 2548);
        sevilla.agregaMunicipio("Guillena", 14251);
        sevilla.agregaMunicipio("Herrera", 6584);
        sevilla.agregaMunicipio("Huévar del Aljarafe", 3406);
        sevilla.agregaMunicipio("Isla Mayor", 5760);
        sevilla.agregaMunicipio("La Algaba", 16862);
        sevilla.agregaMunicipio("La Campana", 5120);
        sevilla.agregaMunicipio("La Luisiana", 4620);
        sevilla.agregaMunicipio("La Puebla de Cazalla", 10837);
        sevilla.agregaMunicipio("La Puebla de los Infantes", 2941);
        sevilla.agregaMunicipio("La Puebla del Río", 11897);
        sevilla.agregaMunicipio("La Rinconada", 40747);
        sevilla.agregaMunicipio("La Roda de Andalucía", 4168);
        sevilla.agregaMunicipio("Lantejuela", 3862);
        sevilla.agregaMunicipio("Las Cabezas de San Juan", 16393);
        sevilla.agregaMunicipio("Las Navas de la Concepción", 1502);
        sevilla.agregaMunicipio("Lebrija", 27767);
        sevilla.agregaMunicipio("Lora de Estepa", 889);
        sevilla.agregaMunicipio("Lora del Río", 18215);
        sevilla.agregaMunicipio("Los Corrales", 4011);
        sevilla.agregaMunicipio("Los Molares", 3669);
        sevilla.agregaMunicipio("Los Palacios y Villafranca", 38778);
        sevilla.agregaMunicipio("Mairena del Alcor", 24354);
        sevilla.agregaMunicipio("Mairena del Aljarafe", 48032);
        sevilla.agregaMunicipio("Marchena", 19416);
        sevilla.agregaMunicipio("Marinaleda", 2578);
        sevilla.agregaMunicipio("Martín de la Jara", 2629);
        sevilla.agregaMunicipio("Montellano", 7035);
        sevilla.agregaMunicipio("Morón de la Frontera", 27200);
        sevilla.agregaMunicipio("Olivares", 9534);
        sevilla.agregaMunicipio("Osuna", 17390);
        sevilla.agregaMunicipio("Palomares del Río", 9426);
        sevilla.agregaMunicipio("Paradas", 6766);
        sevilla.agregaMunicipio("Pedrera", 5098);
        sevilla.agregaMunicipio("Peñaflor", 3627);
        sevilla.agregaMunicipio("Pilas", 14251);
        sevilla.agregaMunicipio("Pruna", 2471);
        sevilla.agregaMunicipio("Salteras", 5619);
        sevilla.agregaMunicipio("San Juan de Aznalfarache", 23455);
        sevilla.agregaMunicipio("San Nicolás del Puerto", 602);
        sevilla.agregaMunicipio("Sanlúcar la Mayor", 14633);
        sevilla.agregaMunicipio("Santiponce", 8666);
        sevilla.agregaMunicipio("Sevilla (capital)", 688714);
        sevilla.agregaMunicipio("Tocina", 9460);
        sevilla.agregaMunicipio("Tomares", 25577);
        sevilla.agregaMunicipio("Umbrete", 9482);
        sevilla.agregaMunicipio("Utrera", 52489);
        sevilla.agregaMunicipio("Valencina de la Concepción", 8051);
        sevilla.agregaMunicipio("Villamanrique de la Condesa", 4678);
        sevilla.agregaMunicipio("Villanueva de San Juan", 980);
        sevilla.agregaMunicipio("Villanueva del Ariscal", 7002);
        sevilla.agregaMunicipio("Villanueva del Río y Minas", 5079);
        sevilla.agregaMunicipio("Villaverde del Río", 7884);
        
        System.out.println("--- APARTADO 1 ---");
        //Mostramos la poblacion total de la provincia
        System.out.println("Poblacion total de Sevilla : " + sevilla.poblacionTotal() + " habitantes");
        System.out.println();
        System.out.println("--- APARTADO 2 ---");
        //Mostramos la poblacion total del municipio Gines
        System.out.println("Poblacion de Gines : " + sevilla.consultaPoblacionMunicipio("Gines") + " habitantes");
        System.out.println();
        System.out.println("--- APARTADO 3 ---");
        //Mostramos cada enumerado de Criterio
        //Siendo primero el municipio con mas numero de habitantes
        System.out.println("Poblacion con mas habitantes: " + sevilla.busquedaSegunCriterio(Criterio.MAYORNUMEROHABITANTES).getNombre());
        //Luego el municipio con el menor numero de habitantes
        System.out.println("Poblacion con menos habitantes: " + sevilla.busquedaSegunCriterio(Criterio.MENORNUMEROHABITANTES).getNombre());
        //Y por ultimo el municipio con el nombre mas largo
        System.out.println("Poblacion con nombre mas largo: " + sevilla.busquedaSegunCriterio(Criterio.NOMBREMASLARGO).getNombre());
        System.out.println();
        System.out.println("--- APARTADO 4 ---");
        //Mostramos las poblaciones con mas de 50000 habitantes (poblaciones de 50000 habitantes no incluidas)
        System.out.println("Poblaciones con mas de 50000 habitantes: ");
        System.out.println(Arrays.toString(sevilla.poblacionesConMasHabitantes(50000)));
        System.out.println();
        System.out.println("--- APARTADO 5 ---");
        //Y por ultimo mostramos una subprovincia donde estan solos los municipios que contienen en su nombre "Cast"
        System.out.println("-------------------------------------");
        System.out.println(sevilla.subProvincia("Cast").muestraContenido());
        System.out.println("-------------------------------------");
        //Y la poblacion total de estos municipios
        System.out.println("TOTAL: " + sevilla.subProvincia("Cast").poblacionTotal() + " habitantes");
        System.out.println("-------------------------------------");
        
        
    }
}