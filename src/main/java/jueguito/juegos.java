package jueguito;

import java.util.ArrayList;
import java.util.List;

public class juegos {
    
    String[] tipos = {"Rey", "Campesino", "Sacerdote", "Criminal", "Vacio"};
    int[] niveles = {1, 1, 2, 2, 2, 3, 3, 3, 3};
    List<Carta> x = new ArrayList();

    public juegos() {
        x = prepararCartas();

    }

    public List<Carta> prepararCartas() {
        for (int i = 0; i < 9; i++) {
            int cartaArriba = (int) (Math.random() * 5);
            int cartaAbajo = (int) (Math.random() * 5);
            if (cartaArriba == 4 || cartaAbajo == 4) {
                x.add(new Carta(tipos[4], tipos[4], i));
                continue;
            }
            x.add(new Carta(tipos[cartaArriba], tipos[cartaAbajo], i));
        }
        System.out.println(x.size());
        return x;
    }

    public List<Carta> calcularVecinos(List<Carta> lista) {
        for (Carta carta : lista) {
            for (Carta carta2 : lista) {
                if (carta.getArriba().equals("Criminal") || carta.getAbajo().equals("Criminal")) {
                    
                }
            }
        }
        return x;
    }

    public List<Carta> calcularPuntuaciones(List<Carta> x) {
        for (Carta carta : x) {
            if (carta.getArriba().equals("Rey")) {
                for (Carta carta2 : x) {

                    if (carta.getArriba().equals("Rey")) {

                    }
                    carta.setPuntuacion(carta.getPuntuacion() + 1);
                }
            }
        }
        return x;
    }

    public int getPuntuacionTotal() {
        int total = 0;
        List<Carta> puntuaciones = x;
        puntuaciones = calcularPuntuaciones(x);
        for (Carta carta : puntuaciones) {
            System.out.println(carta);
        }
        for (Carta carta : puntuaciones) {
            total += carta.getPuntuacion();
        }
        return total;
    }

    public void imprimirJuego() {
        int cont = 0;
        x.clear();
        x = prepararCartas();
        for (Carta carta : x) {
            System.out.println(carta);
            if (cont == 1 || cont == 4 || cont == 8) {
                System.out.print("");
            }
            cont++;

        }
    }

    public static void main(String[] args) {

        juegos x = new juegos();
        x.imprimirJuego();

    }
}
