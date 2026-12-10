public class BuscadorRangos {

    public int primeraAparicion(int[] datos, int objetivo) {
    if (datos == null || datos.length == 0) {
        return -1;
    }
    //TODO 3
    int inicio = 0;
    int fin = datos.length - 1;
    int resultado = -1;

    while (inicio <= fin) {
        int medio = inicio + (fin - inicio) / 2;

        if (datos[medio] == objetivo) {
            resultado = medio;
            fin = medio - 1;
        } else if (datos[medio] < objetivo) {
            inicio = medio + 1;
        } else {
            fin = medio - 1;
        }
    }

    return resultado;
}

    public int ultimaAparicion(int[] datos, int objetivo) {
    if (datos == null || datos.length == 0) {
        return -1;
    }

    int inicio = 0;
    int fin = datos.length - 1;
    int resultado = -1;

    while (inicio <= fin) {
        int medio = inicio + (fin - inicio) / 2;

        if (datos[medio] == objetivo) {
            resultado = medio;
            inicio = medio + 1;
        } else if (datos[medio] < objetivo) {
            inicio = medio + 1;
        } else {
            fin = medio - 1;
        }
    }

    return resultado;
}

    public int contarOcurrencias(int[] datos, int objetivo) {
        int izq = primeraAparicion(datos, objetivo);
        if (izq == -1) {
            return 0;
        }
        int der = ultimaAparicion(datos, objetivo);
        if (der == -1) {
            return 0;
        }
        return der - izq + 1;
    }
}
