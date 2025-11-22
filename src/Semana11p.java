import java.util.*;

public class Semana11p {

    public static void main(String[] args) {

        List<String> listaNombres = new ArrayList<>();

        listaNombres.add("Ana");
        listaNombres.add("Luis");
        listaNombres.add("Pedro");
        listaNombres.add("Ana");

        System.out.println("=== LIST ===");
        System.out.println("Contenido: " + listaNombres);
        System.out.println("Elemento en indice 1: " + listaNombres.get(1));
        listaNombres.remove("Ana");
        System.out.println("Luego de remover 'Ana': " + listaNombres);
        System.out.println();


        Set<String> conjuntoFrutas = new HashSet<>();

        conjuntoFrutas.add("Manzana");
        conjuntoFrutas.add("Uva");
        conjuntoFrutas.add("Pera");
        conjuntoFrutas.add("Uva");

        System.out.println("=== SET ===");
        System.out.println("Contenido (sin repetidos): " + conjuntoFrutas);
        System.out.println("¿Contiene 'Pera'? " + conjuntoFrutas.contains("Pera"));
        conjuntoFrutas.remove("Uva");
        System.out.println("Luego de remover 'Uva': " + conjuntoFrutas);
        System.out.println();
         
    }
    
}
