package jueguito;

public class Carta {

    private String tipo;
    private int nivel;
    private int puntuacion;

    public Carta() {
    }

    public Carta(String tipo, int nivel) {
        this.tipo = tipo;
        this.nivel = nivel;
    }

    public Carta(String tipo, int nivel, int puntuacion) {
        this.tipo = tipo;
        this.nivel = nivel;
        this.puntuacion = puntuacion;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(int puntuacion) {
        this.puntuacion = puntuacion;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    @Override
    public String toString() {
        return tipo + " Nivel: " + nivel + " Puntuacion: " + puntuacion;
    }

}
