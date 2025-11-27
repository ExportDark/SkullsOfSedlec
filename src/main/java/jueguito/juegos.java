package jueguito;

import java.util.ArrayList;
import java.util.List;

public class juegos {

    String[] tipos = {"Rey", "Campesino", "Sacerdote","Criminal","Vacio"};
    int[] niveles = {1, 1, 2, 2, 2, 3, 3, 3, 3};
    List<Carta> x = new ArrayList();

    public juegos() {
        x = prepararCartas();
        
    }
    
    public List<Carta> prepararCartas() {
        for (int i = 0; i < 9; i++) {
            x.add(new Carta(tipos[(int) (Math.random() * 3)], tipos[(int) (Math.random() * 3)], i));
        }
        return x;
    }
    public List<Carta> calcularPuntuaciones(List<Carta> x){
        for (Carta carta : x) {
            if (carta.getTipo().equals("Rey")) {
                for (Carta carta2 : x) {
                    if (carta.getNivel() < carta2.getNivel() && !carta2.getTipo().equals("Vacio")) {
                        carta.setPuntuacion(carta.getPuntuacion() + 1);
                    }
                }
            }
        }
        return x;
    }
    public int getPuntuacionTotal(){
        int total = 0;
        List<Carta> puntuaciones = x;
        puntuaciones = calcularPuntuaciones(x);
        for (Carta carta : puntuaciones) {
            System.out.println(carta);
        }
        for (Carta carta : puntuaciones){
            total += carta.getPuntuacion();
        }
        return total;
    }
    public void imprimirJuego(){
        List<Carta> cartas = calcularPuntuaciones(x);
        for (Carta carta : cartas) {
            System.out.println(carta);
        }
    }
    public static void main(String[] args) {

    juegos x = new juegos();
//    x.imprimirJuego();
        System.out.println("Puntuacion total "+x.getPuntuacionTotal());

    }
}
