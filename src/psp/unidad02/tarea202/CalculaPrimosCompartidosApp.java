package psp.unidad02.tarea202;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static CalcularPrimosWorker.comprobarParametros;
import static javax.swing.text.html.HTML.Attribute.N;

/*
Clase que recibe los parametros, crea el objeto compartido y los workers, espera a que estos últimos finalicen y muestra los resultados
 */
public class CalculaPrimosCompartidosApp{

    //Recibo por linea de comandos dos valores enteros obligatorios y los compruebo
    public static void main(String[] args) {

        CalcularPrimosWorker calcularPrimosWorker = null;

        int n;
        long N;

        try{
            n = Integer.parseInt(args[0]);
            N = Long.parseLong(args[1]);
        } catch (NumberFormatException e) {
            System.err.println("Los valores introducidos no son enteros");
            return;
        }

        if(!calcularPrimosWorker.comprobarParametros(n,N)){
            return;
        }

    }

    static void crearWorkers(){

    }

    static List<Integer> listaPrimos = new ArrayList<>();

    static listaPrimos<> listaHilos(){

    }
}
