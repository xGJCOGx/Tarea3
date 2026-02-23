public class ArbolBinario {

    Nodo Raiz;

    ArbolBinario() {

        Raiz = null;
    }

    void preOrden(Nodo nodo) {

        if (nodo == null)
            return;

        inOrden(nodo.izquierda);
        System.out.print(nodo.valor + " ");
        inOrden(nodo.derecha);
    }

    void postOrden(Nodo nodo) {

        if (nodo == null)
            return;

        postOrden(nodo.izquierda);
        postOrden(nodo.derecha);
        System.out.print(nodo.valor + " ");
    }

    void inOrden(Nodo nodo) {

        if (nodo == null)
            return;

        System.out.print(nodo.valor + " ");
        inOrden(nodo.izquierda);
        inOrden(nodo.derecha);
    }
}
