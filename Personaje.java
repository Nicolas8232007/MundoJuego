
public abstract class Personaje {

    private final String nombre;
    private int nivel;
    private int vidaActual;
    private int vidaMaxima;

    protected Personaje(String nombre, int vidaMaxima) {
        this.nombre = nombre;
        this.vidaMaxima = vidaMaxima;
        this.vidaActual = vidaMaxima;
        this.nivel = 1;
    }

    
    public abstract String atacar();
    public abstract String usarHabilidad();

    public void recibirDaño(int puntos) {
        vidaActual = Math.max(0, vidaActual - puntos);
        System.out.println("Daño"  +  nombre + " recibe " + puntos + " de daño.");
        if (vidaActual == 0) {
            System.out.println("Daño"  +  nombre + " ha caido en combate...");
        }
    }

    public void curar(int puntos) {
        if (vidaActual == 0) {
            System.out.println("derrotado"  +  nombre + " no puede curarse, esta derrotado.");
            return;
        }
        vidaActual = Math.min(vidaMaxima, vidaActual + puntos);
        System.out.println("Sana" + nombre + " recupera " + puntos + " de vida.");
    }

    public void ganarExperiencia(int xp) {
        int nivelesGanados = xp / 20;
        if (nivelesGanados > 0) {
            nivel += nivelesGanados;
            System.out.println("Sube de nivel" + nombre + " sube a nivel " + nivel);
        }
    }

    public String presentarse() {
        return "Soy" + nombre + ", nivel " + nivel + " con " + vidaMaxima + " de vida.";
    }

    public String estadoActual() {
        return "" + nombre + "Vida:" + vidaActual + "/" + vidaMaxima + " | Nivel: " + nivel;
    }

    public String getNombre() {
        return nombre;
    }
}