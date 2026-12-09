import java.util.Comparator;

public class BuscadorProductos {
   // TODO 1: Implemento de búsqueda binaria 
    public int buscarPorCodigo(Producto[] catalogo, int codigoObjetivo) {
    if (catalogo == null || catalogo.length == 0) {
        return -1;
    }

    int inicio = 0;
    int fin = catalogo.length - 1;

    while (inicio <= fin) {
        int medio = inicio + (fin - inicio) / 2;
        int cmp = Integer.compare(catalogo[medio].getCodigo(), codigoObjetivo);

        if (cmp == 0) {
            return medio;
        } else if (cmp < 0) {
            inicio = medio + 1;
        } else {
            fin = medio - 1;
        }
    }

    return -1;
}
    // TODO 2: Implementar busqueda binaria sobre catalogo ordenado usando comparador.compare(catalogo[medio], clave).
    // Retorna el indice encontrado o -1 si no existe.
   public int buscarConComparador(Producto[] catalogo, Producto clave, Comparator<Producto> comparador) {
    if (catalogo == null || catalogo.length == 0 || clave == null || comparador == null) {
        return -1;
    }

    int inicio = 0;
    int fin = catalogo.length - 1;

    while (inicio <= fin) {
        int medio = inicio + (fin - inicio) / 2;
        int cmp = comparador.compare(catalogo[medio], clave);

        if (cmp == 0) {
            return medio;
        } else if (cmp < 0) {
            inicio = medio + 1;
        } else {
            fin = medio - 1;
        }
    }

    return -1;
}
}
