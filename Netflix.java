import java.util.*;

public class Netflix {

    // Clase Pelicula
    static class Pelicula {
        String nombre;
        String categoria;

        public Pelicula(String nombre, String categoria) {
            this.nombre = nombre;
            this.categoria = categoria;
        }

        @Override
        public String toString() {
            return nombre + " (" + categoria + ")";
        }
    }

    public static void main(String[] args) {

    
        // LISTA DE PELICULAS (ArrayList)
        
        ArrayList<Pelicula> catalogo = new ArrayList<>();

        catalogo.add(new Pelicula("Avengers", "Accion"));
        catalogo.add(new Pelicula("Titanic", "Romance"));
        catalogo.add(new Pelicula("Rapidos y Furiosos", "Accion"));
        catalogo.add(new Pelicula("El Conjuro", "Terror"));
        catalogo.add(new Pelicula("Toy Story", "Animacion"));

        System.out.println("=== Catalogo de Netflix ===");
        for (Pelicula p : catalogo) {
            System.out.println(p);
        }

     
        // HASHMAP DE USUARIOS
       
        HashMap<String, String> usuarios = new HashMap<>();

        usuarios.put("user1", "Julian");
        usuarios.put("user2", "Maria");

        System.out.println("\n=== Usuarios registrados ===");
        System.out.println(usuarios);

       
        // BUSQUEDA DE PELICULA (Lista)
        
        String busqueda = "Avengers";

        System.out.println("\nBuscando: " + busqueda);

        for (Pelicula p : catalogo) {
            if (p.nombre.equalsIgnoreCase(busqueda)) {
                System.out.println("Pelicula encontrada: " + p);
            }
        }

      
        // COLA DE REPRODUCCION (Queue)
       
        Queue<Pelicula> colaReproduccion = new LinkedList<>();

        colaReproduccion.add(catalogo.get(0));
        colaReproduccion.add(catalogo.get(2));
        colaReproduccion.add(catalogo.get(4));

        System.out.println("\n=== Reproduciendo peliculas ===");

        while (!colaReproduccion.isEmpty()) {
            System.out.println("Reproduciendo: " + colaReproduccion.poll());
        }

        // GRAFO DE RECOMENDACIONES
        
        HashMap<String, ArrayList<String>> grafo = new HashMap<>();

        grafo.put("Avengers", new ArrayList<>(Arrays.asList("Rapidos y Furiosos")));
        grafo.put("Titanic", new ArrayList<>(Arrays.asList("Toy Story")));
        grafo.put("El Conjuro", new ArrayList<>(Arrays.asList("Avengers")));

        System.out.println("\n=== Recomendaciones ===");

        String peliculaVista = "Avengers";

        if (grafo.containsKey(peliculaVista)) {
            System.out.println("Si viste " + peliculaVista + ", te recomendamos:");
            for (String recomendacion : grafo.get(peliculaVista)) {
                System.out.println("- " + recomendacion);
            }
        }

       
        // ARBOL SIMPLE (Categorias)
      
        TreeMap<String, ArrayList<String>> categorias = new TreeMap<>();

        categorias.put("Accion", new ArrayList<>(Arrays.asList("Avengers", "Rapidos y Furiosos")));
        categorias.put("Romance", new ArrayList<>(Arrays.asList("Titanic")));
        categorias.put("Terror", new ArrayList<>(Arrays.asList("El Conjuro")));

        System.out.println("\n=== Peliculas por categoria ===");

        for (String categoria : categorias.keySet()) {
            System.out.println(categoria + ": " + categorias.get(categoria));
        }
    }
}