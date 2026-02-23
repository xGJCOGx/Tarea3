public class Main {
    public static void main(String[] args) {
    
        ArbolBinario ArbolB = new ArbolBinario();

        //Estructura del árbol
        ArbolB.Raiz = new Nodo(7);
        ArbolB.Raiz.izquierda = new Nodo(4);
        ArbolB.Raiz.derecha = new Nodo(9);
        ArbolB.Raiz.derecha.izquierda = new Nodo(8);
        ArbolB.Raiz.derecha.derecha = new Nodo(10);
        ArbolB.Raiz.izquierda.izquierda = new Nodo(2);
        ArbolB.Raiz.izquierda.derecha = new Nodo(5);
        ArbolB.Raiz.izquierda.izquierda.izquierda = new Nodo(1);
        ArbolB.Raiz.izquierda.izquierda.derecha = new Nodo(3);
        ArbolB.Raiz.izquierda.derecha.derecha = new Nodo(6);
    
        //Recorrido en InOrden
        System.out.println("Recorrido en InOrden: ");
        ArbolB.inOrden(ArbolB.Raiz);

        //Recorrido en PostOrden
        System.out.println("\nRecorrido en PostOrden: ");
        ArbolB.postOrden(ArbolB.Raiz);
        
        //Recorrido en PreOrden
        System.out.println("\nRecorrido en PreOrden: ");
        ArbolB.preOrden(ArbolB.Raiz);
    }
}
