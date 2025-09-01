
 public class Mago extends Personaje {
    public Mago(String nombre, int vidaMaxima) {
        super(nombre, vidaMaxima);
    }

    
    @Override
    public String atacar() {
        return "El mago lanza una bola de fuego.";
    }

    @Override
    public String usarHabilidad() {
        return "El mago invoca un hechizo de sabiduria.";
    }
}