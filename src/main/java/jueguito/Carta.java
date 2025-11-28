package jueguito;

public class Carta {

    private TipoCarta arriba;
    private TipoCarta abajo;
    private int numeroCarta;
    private int puntuacion;
    private int nivel;
    public Carta(int numeroCarta) {
        this.numeroCarta = numeroCarta;
        if (numeroCarta<2) {
            nivel = 1;
        }if (numeroCarta > 1 && numeroCarta <5) {
            nivel = 2;
        }if (numeroCarta>4) {
            nivel = 3;
        }
    }

    public int getNivel() {
        return nivel;
    }
    
    public Carta(TipoCarta arriba, TipoCarta abajo) {
        this.arriba = arriba;
        this.abajo = abajo;
    }

    public TipoCarta getArriba() {
        return arriba;
    }

    public TipoCarta getAbajo() {
        return abajo;
    }
    
    public int getNumeroCarta() {
        return numeroCarta;
    }
    
    public void setArriba(TipoCarta arriba) {
        this.arriba = arriba;
    }

    public void setAbajo(TipoCarta abajo) {
        this.abajo = abajo;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(int puntuacion) {
        this.puntuacion = puntuacion;
    }

    @Override
    public String toString() {
        return "[" + arriba.getTipo() + "] [" + abajo.getTipo() + "]";
    }

}
