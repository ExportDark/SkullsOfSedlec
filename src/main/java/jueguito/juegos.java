package jueguito;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class juegos {

    String[] tipos = {"Rey", "Campesino", "Sacerdote", "Criminal", "Enamorado"};
    List<Carta> x = new ArrayList();
    List<Carta> listaVecinos;

    public juegos(List<Carta>cartas) {
        x = cartas;
        setVecinos(x);
    }
    public juegos() {
        x = prepararCartas();
        setVecinos(x);
    }

    public void setVecinos(List<Carta> lista) {
        List<TipoCarta> vecinos = new ArrayList<>();

        // 0 abajo -> 
        vecinos.add(lista.get(0).getArriba());
        vecinos.add(lista.get(1).getAbajo());
        vecinos.add(lista.get(2).getArriba());
        vecinos.add(lista.get(3).getArriba());
        lista.get(0).getAbajo().setVecinos(vecinos);

        // 0 arriba -> 
        vecinos = new ArrayList<>();
        vecinos.add(lista.get(0).getAbajo());
        vecinos.add(lista.get(1).getArriba());
        lista.get(0).getArriba().setVecinos(vecinos);

        // 1 abajo -> 
        vecinos = new ArrayList<>();
        vecinos.add(lista.get(1).getArriba());
        vecinos.add(lista.get(0).getAbajo());
        vecinos.add(lista.get(3).getArriba());
        vecinos.add(lista.get(4).getArriba());
        lista.get(1).getAbajo().setVecinos(vecinos);

        // 1 arriba -> 
        vecinos = new ArrayList<>();
        vecinos.add(lista.get(0).getArriba());
        vecinos.add(lista.get(1).getAbajo());
        lista.get(1).getArriba().setVecinos(vecinos);

        // 2 abajo -> 
        vecinos = new ArrayList<>();
        vecinos.add(lista.get(2).getArriba());
        vecinos.add(lista.get(3).getAbajo());
        vecinos.add(lista.get(5).getArriba());
        vecinos.add(lista.get(6).getArriba());
        lista.get(2).getAbajo().setVecinos(vecinos);

        // 2 arriba -> 
        vecinos = new ArrayList<>();
        vecinos.add(lista.get(2).getAbajo());
        vecinos.add(lista.get(0).getAbajo());
        vecinos.add(lista.get(3).getArriba());
        lista.get(2).getArriba().setVecinos(vecinos);

        // 3 abajo -> 
        vecinos = new ArrayList<>();
        vecinos.add(lista.get(3).getArriba());
        vecinos.add(lista.get(2).getAbajo());
        vecinos.add(lista.get(4).getAbajo());
        vecinos.add(lista.get(6).getArriba());
        vecinos.add(lista.get(7).getArriba());
        lista.get(3).getAbajo().setVecinos(vecinos);

        // 3 arriba -> 
        vecinos = new ArrayList<>();
        vecinos.add(lista.get(3).getAbajo());
        vecinos.add(lista.get(0).getAbajo());
        vecinos.add(lista.get(1).getAbajo());
        vecinos.add(lista.get(2).getArriba());
        vecinos.add(lista.get(4).getArriba());
        lista.get(3).getArriba().setVecinos(vecinos);

        // 4 abajo -> 
        vecinos = new ArrayList<>();
        vecinos.add(lista.get(4).getArriba());
        vecinos.add(lista.get(3).getAbajo());
        vecinos.add(lista.get(7).getArriba());
        vecinos.add(lista.get(8).getArriba());
        lista.get(4).getAbajo().setVecinos(vecinos);

        // 4 arriba -> 
        vecinos = new ArrayList<>();
        vecinos.add(lista.get(4).getAbajo());
        vecinos.add(lista.get(1).getAbajo());
        vecinos.add(lista.get(3).getArriba());
        lista.get(4).getArriba().setVecinos(vecinos);

        // 5 abajo -> 
        vecinos = new ArrayList<>();
        vecinos.add(lista.get(5).getArriba());
        vecinos.add(lista.get(6).getAbajo());
        lista.get(5).getAbajo().setVecinos(vecinos);

        // 5 arriba ->
        vecinos = new ArrayList<>();
        vecinos.add(lista.get(5).getAbajo());
        vecinos.add(lista.get(2).getAbajo());
        vecinos.add(lista.get(6).getArriba());
        lista.get(5).getArriba().setVecinos(vecinos);

        // 6 abajo -> 
        vecinos = new ArrayList<>();
        vecinos.add(lista.get(6).getArriba());
        vecinos.add(lista.get(5).getAbajo());
        vecinos.add(lista.get(7).getAbajo());
        lista.get(6).getAbajo().setVecinos(vecinos);

        // 6 arriba -> 
        vecinos = new ArrayList<>();
        vecinos.add(lista.get(6).getAbajo());
        vecinos.add(lista.get(2).getAbajo());
        vecinos.add(lista.get(3).getAbajo());
        vecinos.add(lista.get(5).getArriba());
        vecinos.add(lista.get(7).getArriba());
        lista.get(6).getArriba().setVecinos(vecinos);

        // 7 abajo -> 
        vecinos = new ArrayList<>();
        vecinos.add(lista.get(7).getArriba());
        vecinos.add(lista.get(6).getAbajo());
        vecinos.add(lista.get(8).getAbajo());
        lista.get(7).getAbajo().setVecinos(vecinos);

        // 7 arriba -> 7
        vecinos = new ArrayList<>();
        vecinos.add(lista.get(7).getAbajo());
        vecinos.add(lista.get(3).getAbajo());
        vecinos.add(lista.get(4).getAbajo());
        vecinos.add(lista.get(6).getArriba());
        vecinos.add(lista.get(8).getArriba());
        lista.get(7).getArriba().setVecinos(vecinos);

        // 8 abajo -> 
        vecinos = new ArrayList<>();
        vecinos.add(lista.get(8).getArriba());
        vecinos.add(lista.get(7).getAbajo());
        lista.get(8).getAbajo().setVecinos(vecinos);

        // 8 arriba -> 
        vecinos = new ArrayList<>();
        vecinos.add(lista.get(8).getAbajo());
        vecinos.add(lista.get(7).getArriba());
        vecinos.add(lista.get(4).getAbajo());
        lista.get(8).getArriba().setVecinos(vecinos);

    }

    public List<Carta> prepararCartas() {
        for (int i = 0; i < 9; i++) {
            int cartaArriba = (int) (Math.random() * 5);
            int cartaAbajo = (int) (Math.random() * 5);
            Carta carta = new Carta(i);
            carta.setArriba(new TipoCarta(tipos[cartaArriba], i));
            carta.setAbajo(new TipoCarta(tipos[cartaAbajo], i));
            x.add(carta);
        }
        return x;
    }

    public int getPuntuacionEnamorado() {
        int puntos = 0;
        for (Carta enamorado : x) {
            if (enamorado.getArriba().getTipo().equals("Enamorado") && !enamorado.getArriba().esEnamorado()) {
                List<TipoCarta>vecinosArriba = enamorado.getArriba().getVecinos();
                
                Collections.shuffle(vecinosArriba);
                for (TipoCarta vecinoArriba : vecinosArriba) {
                    if (vecinoArriba.getTipo().equals("Enamorado") && !vecinoArriba.esEnamorado()) {
                        System.out.println("CartaActualArriba: " + enamorado.getNumeroCarta() + " " + enamorado.getArriba().getTipo());
                        System.out.println("Vecino: " + vecinoArriba.getNumeroCarta() + " " + vecinoArriba.getTipo());
                        enamorado.getArriba().setYaEnamorado(true);
                        vecinoArriba.setYaEnamorado(true);
                        puntos++;
                        break;
                    }
                }
            }
            if (enamorado.getAbajo().getTipo().equals("Enamorado") && !enamorado.getAbajo().esEnamorado()) {
                List<TipoCarta>vecinosAbajo = enamorado.getAbajo().getVecinos();
                Collections.shuffle(vecinosAbajo);
                for (TipoCarta vecinoAbajo : vecinosAbajo) {
                    if (vecinoAbajo.getTipo().equals("Enamorado") && !vecinoAbajo.esEnamorado()) {
                        System.out.println("CartaActualAbajo: " + enamorado.getNumeroCarta() + " " + enamorado.getAbajo().getTipo());
                        System.out.println("Vecino: " + vecinoAbajo.getNumeroCarta() + " " + vecinoAbajo.getTipo());
                        enamorado.getAbajo().setYaEnamorado(true);
                        vecinoAbajo.setYaEnamorado(true);
                        puntos++;
                        break;
                    }
                }
            }
        }
        return puntos;
    }

    public int getPuntuacionCriminal() {
        int puntos = 0;
        for (Carta criminal : x) {
            if (criminal.getArriba().getTipo().equals("Criminal")) {
                for (TipoCarta vecinoArriba : criminal.getArriba().getVecinos()) {
                    if (vecinoArriba.getTipo().equals("Sacerdote")) {
                        System.out.println("CartaActualArriba: " + criminal.getNumeroCarta() + " " + criminal.getArriba().getTipo());
                        System.out.println("Vecino: " + vecinoArriba.getNumeroCarta() + " " + vecinoArriba.getTipo());
                        puntos++;
                        break;
                    }
                }
            }
            if (criminal.getAbajo().getTipo().equals("Criminal")) {
                for (TipoCarta vecinoAbajo : criminal.getAbajo().getVecinos()) {
                    if (vecinoAbajo.getTipo().equals("Sacerdote")) {
                        System.out.println("CartaActualAbajo: " + criminal.getNumeroCarta() + " " + criminal.getAbajo().getTipo());
                        System.out.println("Vecino: " + vecinoAbajo.getNumeroCarta() + " " + vecinoAbajo.getTipo());
                        puntos++;
                        break;
                    }
                }
            }
        }
        return puntos;
    }

    public int getPuntuacionReyes() {
        int puntos = 0;
        for (Carta rey : x) {
            if (rey.getArriba().getTipo().equals("Rey")) {
                for (Carta carta : x) {
                    if ((carta.getNivel() >= rey.getNivel())) {
                        if (carta.getNivel() == rey.getNivel()
                                && (carta.getAbajo().getTipo().equals("Rey")
                                || carta.getAbajo().getTipo().equals("Campesino"))) { //es mismo nivel
                            puntos++;
                            continue;
                        }
                        if ((carta.getNivel() > rey.getNivel())
                                && (carta.getArriba().getTipo().equals("Rey")
                                || carta.getAbajo().getTipo().equals("Rey")
                                || carta.getArriba().getTipo().equals("Campesino")
                                || carta.getAbajo().getTipo().equals("Campesino"))) {
                            if (carta.getArriba().getTipo().equals(carta.getAbajo().getTipo())
                                    || carta.getArriba().getTipo().equals("Rey") && carta.getAbajo().getTipo().equals("Campesino")
                                    || carta.getArriba().getTipo().equals("Campesino") && carta.getAbajo().getTipo().equals("Rey")) {
                                puntos += 2;
                                continue;
                            }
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
                            continue;
                        }
                        puntos += 1;
                    }
                }
            }
        }
        return puntos;
    }

    public void imprimirJuego() {
        int[] cortes = {2, 5, 9};
        int index = 0;

        int maxCartas = 4;         // la fila más larga
        int ancho = 12;            // ancho fijo por carta

        for (int fila = 0; fila < cortes.length; fila++) {
            int cartasEnFila = (fila == 0) ? 2 : (fila == 1) ? 3 : 4;
            int espacios = (maxCartas - cartasEnFila) * (ancho / 2);
            System.out.print(" ".repeat(espacios));
            for (int i = index; i < cortes[fila]; i++) {
                String arriba = "[" + x.get(i).getArriba().getTipo() + "]";
                System.out.printf("%-" + ancho + "s", arriba);
            }
            System.out.print("\n");
            System.out.print(" ".repeat(espacios));
            for (int i = index; i < cortes[fila]; i++) {
                String abajo = "[" + x.get(i).getAbajo().getTipo() + "]";
                System.out.printf("%-" + ancho + "s", abajo);
            }
            System.out.print("\n\n");
            index = cortes[fila];
        }
    }

    public static void main(String[] args) {

        juegos x = new juegos();
        x.imprimirJuego();
        System.out.println("Puntos Rey: " + x.getPuntuacionReyes());
        System.out.println("Puntos Criminal: " + x.getPuntuacionCriminal());
        System.out.println("Puntos Enamorado: " + x.getPuntuacionEnamorado());
    }
}
