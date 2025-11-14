public class Nodo{
    private int dato;
    private Nodo next;

    //constructor
    public Nodo(int dato){
        this.dato = dato;
        this.next = null;
    }

    //Metodos getters
    public int getDato(){
        return dato;
    }

    public void setDato(int dato){
        this.dato = dato;
    }

    public Nodo getNext(){
        return next;
    }

    public void setNext(Nodo next){
        this.next = next;
    }
}