import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("-----ATRACO EN LEONIDA: PLAN DEL GOLPE -----");
        Scanner sc = new Scanner(System.in);
        int[] botines = {4500, 1200, 8000, 3000, 6500};
        String[] etapas = {"Reconocimiento", "Ingreso", "Caja fuerte", "Escape", "Lavado"};
        int total = 0, botinmayor = 0;
        for (int i = 0; i < botines.length; i++) {
            total += botines[i];
            if (botines[i] > botines[botinmayor]) {
                botinmayor = i;
            }
        }
        double promedio = (double) total / botines.length;
        System.out.println("Etapas del golpe: " + etapas.length);
        System.out.println("Total del botin: $" + total);
        System.out.println("Promedio por etapa: $" + promedio);
        System.out.println("Etapa mas rentable: " + etapas[botinmayor] + " ($" + botines[botinmayor] + ")");
        System.out.print("Numero de etapa (0 a " + (etapas.length - 1) + "): ");
        int indice = sc.nextInt();

        if (indice >= 0 && indice < etapas.length) {
            System.out.println(etapas[indice] + " deja $" + botines[indice]);
        } else {
            System.out.println("Indice fuera de rango: " + indice);
        }

        String[] zonas = {"Ambrosia", "Grassrivers", "Port Gellhorn"};
        String[] turnos = {"Madrugada", "Manana", "Tarde", "Noche"};
        int[][] policias = {{2, 5, 3, 1}, {4, 4, 6, 2}, {2, 2, 3, 3}};
        int menorTotal = 0, zonaMenorTotal = 0, filaMin = 0, columnaMin = 0, totalZona = 0;
        System.out.println("Matriz de " + zonas.length + " zonas x " + turnos.length + " turnos");
        for (int fila = 0; fila < policias.length; fila++) {
            for (int columna = 0; columna < policias[fila].length; columna++) {
                totalZona += policias[fila][columna];
                if (fila == 0 || totalZona < menorTotal) {
                    menorTotal = totalZona;
                    zonaMenorTotal = fila;
                }
                if (policias[fila][columna] < policias[filaMin][columnaMin]) {
                    filaMin = fila;
                    columnaMin = columna;
                }
            }
            System.out.println(zonas[fila] + ": " + totalZona + " policias");
            if (totalZona < menorTotal) {
                menorTotal = totalZona;
                zonaMenorTotal = fila;
            }
        }
        System.out.println("Zona menos vigilada: " + zonas[zonaMenorTotal] + " (" + menorTotal + ")");
        System.out.println("Mejor ventana: " + zonas[filaMin] + " en turno " + turnos[columnaMin]
                + " (valor minimo: " + policias[filaMin][columnaMin] + ")");

        ArrayList<String> mochila = new ArrayList<>();
        mochila.add("Mascara");
        mochila.add("Taladro");
        mochila.add("Radio");
        mochila.add("Explosivo");

        System.out.println("Items: " + mochila.size());
        System.out.println("Segundo item: " + mochila.get(1));
        mochila.remove(1);
        System.out.println("Tras remove(1): " + mochila.size() + " items, segundo: " + mochila.get(1));
        System.out.println("Mochila final:");
        for (String item : mochila) {
            System.out.println(" - " + item);
        }

        Conductor lucia = new Conductor("Lucia", 8, 3000, "Pegassi Zorrusso");
        Conductor jason = new Conductor("Jason", 6, 2500, "Karin Sultan");
        Integrante cuervo = new Conductor("Cuervo", 9, 4000, "Coil Brawler");

        lucia.presentarse();
        jason.presentarse();
        lucia.entrenar(1);
        jason.entrenar(5);

        System.out.println("Nivel de Lucia tras entrenar 1: " + lucia.getNivel());
        System.out.println("Nivel de Jason tras entrenar 5: " + jason.getNivel());

        cuervo.presentarse();
        lucia.ficha();
        jason.ficha();
        cuervo.ficha();

        Golpe banco = new Golpe("Banco de Leonida", 2);
        Golpe joyeria = new Golpe("Joyeria Vice", 4);
        System.out.println("Reclutar a Lucia en Banco de Leonida: " + banco.reclutar(lucia));
        System.out.println("Reclutar a Jason en Banco de Leonida: " + banco.reclutar(jason));
        System.out.println("Reclutar a Cuervo en Banco de Leonida: " + banco.reclutar(cuervo));
        banco.mostrarEquipo();
        System.out.println("Reclutar a Cuervo en Joyeria Vice: " + joyeria.reclutar(cuervo));
        System.out.println("Pago total Banco de Leonida: $" + banco.pagoTotal());
        System.out.println("Pago total Joyeria Vice: $" + joyeria.pagoTotal());
        banco.comparar(joyeria);
        sc.close();
    }
}
