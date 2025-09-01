import java.util.*;

public class Mundo {
    public static void main(String[] args) {
        
        List<Personaje> grupo = new ArrayList<>();
        grupo.add(new Guerrero("Vegeta", 120));
        grupo.add(new Mago("Goku", 80));
        grupo.add(new Bruja("Milk", 90));

        
        System.out.println("Bienvenido al reino lejano...\n");
        for (Personaje p : grupo) {
            System.out.println(p.presentarse());
        }

        System.out.println("\nComienza la aventura...\n");

        for (Personaje p : grupo) {
            System.out.println("Turno de " + p.getNombre());
            System.out.println(p.atacar());
            System.out.println(p.usarHabilidad());

            
            p.recibirDaño(15);
            p.curar(5);
            p.ganarExperiencia(25);

      
            System.out.println(p.estadoActual());
            System.out.println("-----------------------------------\n");
        }
    }
}