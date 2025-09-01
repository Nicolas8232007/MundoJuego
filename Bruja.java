
public class Bruja extends Personaje {
    public Bruja(String nombre, int vidaMaxima) {
        super(nombre, vidaMaxima);
    }

    
    @Override
    public String atacar() {
        return "La bruja ataca por la espalda con sus hechizos.";
    }

    @Override
    public String usarHabilidad() {
        return "La bruja se esconde en las sombras.";
    }
}