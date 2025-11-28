package jueguito;

import java.util.ArrayList;
import java.util.List;

public class juegos {

    String[] tipos = {"Rey", "Campesino", "Sacerdote", "Criminal"};
    List<Carta> x = new ArrayList();
    List<Carta> listaVecinos;

    public juegos() {
        x = prepararCartas();

    }

    public void setVecinos(List<Carta> lista) {
        List<TipoCarta> vecinos = new ArrayList<>();

        // 0 abajo -> 0.arriba, 2.arriba, 3.arriba
        vecinos.add(lista.get(0).getArriba());
        vecinos.add(lista.get(2).getArriba());
        vecinos.add(lista.get(3).getArriba());
        lista.get(0).getAbajo().setVecinos(vecinos);
        vecinos.clear();

        // 0 arriba -> 0.abajo, 2.abajo
        vecinos.add(lista.get(0).getAbajo());
        vecinos.add(lista.get(2).getAbajo());
        lista.get(0).getArriba().setVecinos(vecinos);
        vecinos.clear();

        // 1 abajo -> 1.arriba, 3.arriba, 4.arriba
        vecinos.add(lista.get(1).getArriba());
        vecinos.add(lista.get(3).getArriba());
        vecinos.add(lista.get(4).getArriba());
        lista.get(1).getAbajo().setVecinos(vecinos);
        vecinos.clear();

        // 1 arriba -> 1.abajo, 3.abajo
        vecinos.add(lista.get(1).getAbajo());
        vecinos.add(lista.get(3).getAbajo());
        lista.get(1).getArriba().setVecinos(vecinos);
        vecinos.clear();

        // 2 abajo -> 2.arriba, 5.arriba, 6.arriba
        vecinos.add(lista.get(2).getArriba());
        vecinos.add(lista.get(5).getArriba());
        vecinos.add(lista.get(6).getArriba());
        lista.get(2).getAbajo().setVecinos(vecinos);
        vecinos.clear();

        // 2 arriba -> 2.abajo, 0.abajo, 3.arriba
        vecinos.add(lista.get(2).getAbajo());
        vecinos.add(lista.get(0).getAbajo());
        vecinos.add(lista.get(3).getArriba());
        lista.get(2).getArriba().setVecinos(vecinos);
        vecinos.clear();

        // 3 abajo -> 3.arriba, 6.arriba, 7.arriba
        vecinos.add(lista.get(3).getArriba());
        vecinos.add(lista.get(6).getArriba());
        vecinos.add(lista.get(7).getArriba());
        lista.get(3).getAbajo().setVecinos(vecinos);
        vecinos.clear();

        // 3 arriba -> 3.abajo, 0.arriba, 1.arriba, 2.arriba, 4.arriba
        vecinos.add(lista.get(3).getAbajo());
        vecinos.add(lista.get(0).getArriba());
        vecinos.add(lista.get(1).getArriba());
        vecinos.add(lista.get(2).getArriba());
        vecinos.add(lista.get(4).getArriba());
        lista.get(3).getArriba().setVecinos(vecinos);
        vecinos.clear();

        // 4 abajo -> 4.arriba, 7.arriba, 8.arriba
        vecinos.add(lista.get(4).getArriba());
        vecinos.add(lista.get(7).getArriba());
        vecinos.add(lista.get(8).getArriba());
        lista.get(4).getAbajo().setVecinos(vecinos);
        vecinos.clear();

        // 4 arriba -> 4.abajo, 1.abajo, 3.arriba
        vecinos.add(lista.get(4).getAbajo());
        vecinos.add(lista.get(1).getAbajo());
        vecinos.add(lista.get(3).getArriba());
        lista.get(4).getArriba().setVecinos(vecinos);
        vecinos.clear();

        // 5 abajo -> 5.arriba
        vecinos.add(lista.get(5).getArriba());
        lista.get(5).getAbajo().setVecinos(vecinos);
        vecinos.clear();

        // 5 arriba -> 5.abajo, 2.abajo, 6.arriba
        vecinos.add(lista.get(5).getAbajo());
        vecinos.add(lista.get(2).getAbajo());
        vecinos.add(lista.get(6).getArriba());
        lista.get(5).getArriba().setVecinos(vecinos);
        vecinos.clear();

        // 6 abajo -> 6.arriba
        vecinos.add(lista.get(6).getArriba());
        lista.get(6).getAbajo().setVecinos(vecinos);
        vecinos.clear();

        // 6 arriba -> 6.abajo, 2.abajo, 3.abajo, 5.arriba, 7.arriba
        vecinos.add(lista.get(6).getAbajo());
        vecinos.add(lista.get(2).getAbajo());
        vecinos.add(lista.get(3).getAbajo());
        vecinos.add(lista.get(5).getArriba());
        vecinos.add(lista.get(7).getArriba());
        lista.get(6).getArriba().setVecinos(vecinos);
        vecinos.clear();

        // 7 abajo -> 7.arriba
        vecinos.add(lista.get(7).getArriba());
        lista.get(7).getAbajo().setVecinos(vecinos);
        vecinos.clear();

        // 7 arriba -> 7.abajo, 3.abajo, 4.abajo, 6.arriba, 8.arriba
        vecinos.add(lista.get(7).getAbajo());
        vecinos.add(lista.get(3).getAbajo());
        vecinos.add(lista.get(4).getAbajo());
        vecinos.add(lista.get(6).getArriba());
        vecinos.add(lista.get(8).getArriba());
        lista.get(7).getArriba().setVecinos(vecinos);
        vecinos.clear();

        // 8 abajo -> 8.arriba
        vecinos.add(lista.get(8).getArriba());
        lista.get(8).getAbajo().setVecinos(vecinos);
        vecinos.clear();

        // 8 arriba -> 8.abajo, 4.abajo, 7.arriba, 9.arriba
        vecinos.add(lista.get(8).getAbajo());
        vecinos.add(lista.get(4).getAbajo());
        vecinos.add(lista.get(7).getArriba());
        vecinos.add(lista.get(9).getArriba());
        lista.get(8).getArriba().setVecinos(vecinos);
        vecinos.clear();

        // 9 abajo -> 9.arriba
        vecinos.add(lista.get(9).getArriba());
        lista.get(9).getAbajo().setVecinos(vecinos);
        vecinos.clear();

        // 9 arriba -> 9.abajo, 4.abajo, 8.arriba
        vecinos.add(lista.get(9).getAbajo());
        vecinos.add(lista.get(4).getAbajo());
        vecinos.add(lista.get(8).getArriba());
        lista.get(9).getArriba().setVecinos(vecinos);
        vecinos.clear();
    }

    public List<Carta> prepararCartas() {
        for (int i = 0; i < 9; i++) {
            int cartaArriba = (int) (Math.random() * 4);
            int cartaAbajo = (int) (Math.random() * 4);
            Carta carta = new Carta(i);
            carta.setArriba(new TipoCarta(tipos[cartaArriba], i));
            carta.setAbajo(new TipoCarta(tipos[cartaAbajo], i));
            x.add(carta);
        }
        return x;
    }

    public List<Carta> calcularPuntuaciones(List<Carta> x) {
        return x;
    }
//4 4

    public int getPuntuacionReyes() {
        int puntos = 0;
        for (Carta rey : x) {
            if (rey.getArriba().getTipo().equals("Rey")) {
                for (Carta carta : x) {
                    if ((carta.getNivel() >= rey.getNivel())) {
                        if (carta.getNivel() == rey.getNivel()
                                && (carta.getAbajo().getTipo().equals("Rey")
                                || carta.getAbajo().getTipo().equals("Campesino"))) { //es mismo nivel
                            System.out.println("arriba == lv: \n" + carta.getArriba().getTipo() + " " + carta.getAbajo().getTipo() + "\n");
                            puntos++;
                            continue;
                        }//es mayor nivel ↓ 6 4 3
                        if ((carta.getNivel() > rey.getNivel())
                                && (carta.getArriba().getTipo().equals("Rey")
                                || carta.getAbajo().getTipo().equals("Rey")
                                || carta.getArriba().getTipo().equals("Campesino")
                                || carta.getAbajo().getTipo().equals("Campesino"))) {
                            if (carta.getArriba().getTipo().equals(carta.getAbajo().getTipo())
                                    || carta.getArriba().getTipo().equals("Rey") && carta.getAbajo().getTipo().equals("Campesino")
                                    || carta.getArriba().getTipo().equals("Campesino") && carta.getAbajo().getTipo().equals("Rey")) {
                                puntos += 2;
                                System.out.println("arriba == cartas: \n" + carta.getArriba().getTipo() + " " + carta.getAbajo().getTipo() + "\n");
                                continue;
                            }
                            System.out.println("arriba: \n" + carta.getArriba().getTipo() + " " + carta.getAbajo().getTipo() + "\n");

                            puntos++;
                        }
                    }
                }
            }
            if (rey.getAbajo().getTipo().equals("Rey")) {
                for (Carta carta : x) {
                    if ((carta.getNivel() > rey.getNivel())
                            && (carta.getArriba().getTipo().equals("Rey")
                            || carta.getAbajo().getTipo().equals("Rey")
                            || carta.getArriba().getTipo().equals("Campesino")
                            || carta.getAbajo().getTipo().equals("Campesino"))) {
                        if (carta.getArriba().getTipo().equals(carta.getAbajo().getTipo())
                                || carta.getArriba().getTipo().equals("Rey") && carta.getAbajo().getTipo().equals("Campesino")
                                || carta.getArriba().getTipo().equals("Campesino") && carta.getAbajo().getTipo().equals("Rey")) {
                            puntos += 2;
                            System.out.println("abajo == cartas: \n" + carta.getArriba().getTipo() + " " + carta.getAbajo().getTipo() + "\n");
                            continue;
                        }
                        System.out.println("abajo: \n" + carta.getArriba().getTipo() + " " + carta.getAbajo().getTipo() + "\n");
                        puntos += 1;
                    }//5 4
                }
            }
        }
        return puntos;
    }

    public void imprimirJuego() {
        int cont = 0;
        x.clear();
        x = prepararCartas();

        for (Carta carta : x) {
            System.out.print(carta + "   ");  // ← espacio entre cartas

            if (cont == 1 || cont == 4 || cont == 8) {
                System.out.print("\n");
            }
            cont++;
        }
    }

    public static void main(String[] args) {

        juegos x = new juegos();
        x.imprimirJuego();
        System.out.println(x.getPuntuacionReyes());

    }
}
