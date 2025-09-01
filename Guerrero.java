
 public class Guerrero extends Personaje {
    public Guerrero(String nombre, int vidaMaxima) {
        super(nombre, vidaMaxima);
    }

    
    @Override
    public String atacar() {
        return "El guerrero golpea con su espada afilada.";
    }

    @Override
    public String usarHabilidad() {
        return "El guerrero levanta su escudo y se protege.";
    }
}
