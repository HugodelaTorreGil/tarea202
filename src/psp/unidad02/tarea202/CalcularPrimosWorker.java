package psp.unidad02.tarea202;

/*

 */
public class CalcularPrimosWorker implements Runnable {

    @Override
    public void run() {

    }

}

/*
Metodo que comprueba que los metodos introducidos están bien y cumplen con las especificaciones
 */
static boolean comprobarParametros(int n, long N){

    if(n>N){
        System.err.println("El primer valor es mayor que el segundo");
        return false;
    }else if (n < 0 || N < 0) {
        System.err.println("Valores negativos detectados");
        return false;
    }
    return true;
}

static int numeroNucleos(){
    return Runtime.getRuntime().availableProcessors();
}

static void repartir(int numeroNucleos, int n, long N){
    long total = N - n + 1;
    long tamanoSegmentos = total / numeroNucleos;
    long resto = total % numeroNucleos;
}
}
