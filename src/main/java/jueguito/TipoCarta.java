package jueguito;

import java.util.ArrayList;
import java.util.List;

public class TipoCarta {
    private String tipo;
    private boolean yaEnamorado;
    private int numeroCarta;
    private List<TipoCarta> vecinos = new ArrayList<>();
    public TipoCarta() {
    }

    public boolean esEnamorado() {
        return yaEnamorado;
    }

    public void setYaEnamorado(boolean yaEnamorado) {
        this.yaEnamorado = yaEnamorado;
    }
    
    public void setNumeroCarta(int numeroCarta) {
        this.numeroCarta = numeroCarta;
    }

    public int getNumeroCarta() {
        return numeroCarta;
    }

    public TipoCarta(String tipo, int numeroCarta) {
        this.tipo = tipo;
        this.numeroCarta = numeroCarta;
    }
    
    public void setVecinos(List<TipoCarta> vecinos) {
        this.vecinos = vecinos;
    }

    public List<TipoCarta> getVecinos() {
        return vecinos;
    }

    public TipoCarta(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "# "+numeroCarta + " "+ tipo;
    }
    
}
