public class Lista{
    private Nodo head;

    //Constructor
    public Lista(){
        this.head = null;
    }

    //-------------------Metodos-------------------
    //Metodo INSERTAR (al final)
    public void insertar(int dato){
        Nodo nuevo = new Nodo(dato);

        if(head == null){
            head = nuevo;
        } else {
            Nodo actual = head;
            while(actual.getNext() != null){
                actual = actual.getNext(); //avanza hasta el final
            }
            actual.getNext(nuevo);
        }
    }

    //Metodo MOSTRAR LISTA
    public void mostrar(){
        Nodo actual = head;
        while(actual != null){
            System.out.print(actual.getDato() + " ");
            actual = actual.getNext();
        }
        System.out.println();
    }

    // Metodos adicionales (getters)
    public Nodo getHead(){
        return head;
    }

    public void setHead(Nodo n){
        head = n;
    }
    
    //------------------METODOS DE BUSQUEDA------------------
    //BUSQUEDA SECUENCIAL
    public int busquedaSecuencial(int key){
        Nodo actual = head;
        int index = 0;

        while(actual != null){
            if(actual.getDato() == key){
                return index;
            }
            actual = actual.getNext();
            index++;
        }
        return -1;
    }

    //------------------METODOS DE ORDENAMIENTOS------------------
    //BURBUJA
    public void bubbleSort(){
        if(head == null){
            return;
        }
        boolean swapped;

        do{
            swapped = false;
            Nodo actual = head;
            while(actual.getNext() != null){
                if (actual.getDato() > actual.getNext().getDato()) {
                    int temp = actual.getDato();
                    actual.setDato(actual.getNext().getDato());
                    actual.getNext().setDato(temp);
                    swapped = true;
                }
                actual = actual.getNext();
            }
        }while (swapped);
    }

    //INSERTION SORT
    public void insertionSort(){
        Nodo sorted = null;
        Nodo actual = head;

        while(actual != null){
            Nodo next = actual.getNext();
            sorted = insertarOrdenado(sorted, actual);
            actual = next;
        }
        head = sorted;
    }

    //metodo para insertar ordenado
    private Nodo insertarOrdenado(Nodo head, Nodo nuevo){
        if (head == null || nuevo.getDato() < head.getDato()){
            nuevo.setNext(head);
            return nuevo;
        }
        Nodo temp = head;
        while(temp.getNext() != null && temp.getNext.getDato() < nuevo.getDato()){
            temp = temp.getNext();
        }

        nuevo.setNext(temp.getNext());
        temp.setNext(nuevo);
        return head;
    }
    
    //SELECCTION SORT
    public void selectionSort(){
        Nodo actual = head;

        while(actual != null){
            Nodo min = actual;
            Nodo temp = actual.getNext();

            while(temp != null){
                if(temp.getDato() < min.getDato()){
                    min = temp;
                }
                temp = temp.getNext();
            }
            int x = actual.getDato();
            actual.dato = min.getDato();
            min.setDato(x);

            actual = actual.getNext();
        }
    }

}