import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("¿Qué desea usar?");
        System.out.println("1. Array");
        System.out.println("2. Lista");
        int opcion = sc.nextInt();

        // ---------------------- ARRAY ----------------------
        if (opcion == 1) {

            System.out.print("Tamaño del array: ");
            int n = sc.nextInt();

            AlgoritmosArray arr = new AlgoritmosArray(n);

            System.out.println("Ingrese los números:");
            for (int i = 0; i < n; i++) {
                arr.agregar(sc.nextInt());
            }

            System.out.println("\n¿Qué desea hacer?");
            System.out.println("1. Ordenar");
            System.out.println("2. Buscar");
            int accion = sc.nextInt();

            if (accion == 1) {
                System.out.println("Método de ordenamiento:");
                System.out.println("1. Burbuja");
                System.out.println("2. Insertion Sort");
                System.out.println("3. Selection Sort");
                int metodo = sc.nextInt();

                switch (metodo) {
                    case 1 -> arr.bubbleSort();
                    case 2 -> arr.insertionSort();
                    case 3 -> arr.selectionSort();
                }

                System.out.println("Array ordenado:");
                arr.mostrar();
            }

            else if (accion == 2) {
                System.out.print("Número a buscar: ");
                int key = sc.nextInt();

                System.out.println("Método de búsqueda:");
                System.out.println("1. Secuencial");
                System.out.println("2. Binaria (array debe estar ordenado)");
                int metodo = sc.nextInt();

                int pos = switch (metodo) {
                    case 1 -> arr.busquedaSecuencial(key);
                    case 2 -> arr.busquedaBinaria(key);
                    default -> -1;
                };

                if (pos == -1) System.out.println("No encontrado.");
                else System.out.println("Encontrado en posición: " + pos);
            }
        }

        // ---------------------- LISTA ----------------------
        else if (opcion == 2) {

            Lista lista = new Lista();

            System.out.print("¿Cuántos números desea ingresar? ");
            int n = sc.nextInt();

            System.out.println("Ingrese los números:");
            for (int i = 0; i < n; i++) {
                lista.insertar(sc.nextInt());
            }

            System.out.println("\n¿Qué desea hacer?");
            System.out.println("1. Ordenar");
            System.out.println("2. Buscar");
            int accion = sc.nextInt();

            if (accion == 1) {
                System.out.println("Método de ordenamiento:");
                System.out.println("1. Burbuja");
                System.out.println("2. Insertion Sort");
                System.out.println("3. Selection Sort");
                int metodo = sc.nextInt();

                switch (metodo) {
                    case 1 -> lista.bubbleSort();
                    case 2 -> lista.insertionSort();
                    case 3 -> lista.selectionSort();
                }

                System.out.println("Lista ordenada:");
                lista.mostrar();
            }

            else if (accion == 2) {
                System.out.print("Número a buscar: ");
                int key = sc.nextInt();

                int pos = lista.busquedaSecuencial(key);

                if (pos == -1) System.out.println("No encontrado.");
                else System.out.println("Encontrado en posición: " + pos);
            }
        }

        else {
            System.out.println("Opción inválida.");
        }

        sc.close();
    }
}
