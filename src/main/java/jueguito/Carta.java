package jueguito;

import java.util.List;

public class Carta {

    private String arriba;
    private String abajo;
    private int nivel;
    private int puntuacion;
    private List<Carta> vecinos;

    public Carta() {
    }

    public Carta(String arriba, String abajo, int nivel) {
        this.arriba = arriba;
        this.abajo = abajo;
        this.nivel = nivel;
    }

    public Carta(String arriba, String abajo, int nivel, int puntuacion, List<Carta> vecinos) {
        this.arriba = arriba;
        this.abajo = abajo;
        this.nivel = nivel;
        this.puntuacion = puntuacion;
        this.vecinos = vecinos;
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

    public String getAbajo() {
        return abajo;
    }

    public void setArriba(String arriba) {
        this.arriba = arriba;
    }

    public String getArriba() {
        return arriba;
    }

    public List<Carta> getVecinos() {
        return vecinos;
    }

    public void setAbajo(String abajo) {
        this.abajo = abajo;
    }

    public void setVecinos(List<Carta> vecinos) {
        this.vecinos = vecinos;
    }
    

    @Override
    public String toString() {
        return "["+arriba+"]"+""+"["+abajo+"]";
    }

}
