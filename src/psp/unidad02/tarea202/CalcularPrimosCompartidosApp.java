package psp.unidad02.tarea202;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CalcularPrimosCompartidosApp {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        try{
            System.out.println("Parametro 1:");
            int parametro1 = scanner.nextInt();
            System.out.println("Parametro 2:");
            int parametro2 = scanner.nextInt();

            comprobarParametros(parametro1, parametro2);

        }catch(NumberFormatException e){
            System.err.println("Valor introducido incorrecto");
        }

    }

    /*
    Lista que guarda los primos
     */
    private final List<Integer> primos = new ArrayList<>();

    private synchronized void anadirPrimo(int n){
        primos.add(n);
    }

    private synchronized List<Integer> obtenerPrimos(){
        return new ArrayList<>(primos);
    }

    private static void comprobarParametros(int parametro1, int parametro2) {
        if(parametro1 > parametro2){
            System.err.println("El primer parámetro es mayor o igual que el segundo");
        }
        if(parametro1 == parametro2){
            System.err.println("Los parametros introducidos son iguales");
        }

        if(parametro1 < 0 || parametro2 < 0){
            System.err.println("Valor introducido menor que 0");
        }
    }
}
