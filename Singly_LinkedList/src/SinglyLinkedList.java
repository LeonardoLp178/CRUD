public class SinglyLinkedList {
    private Nodo head;

    public void add(int data){
        //creacion de un nodo
        Nodo newNodo=new Nodo(data);
        //verificando que la lista este vacia, entonces el nuevo nodo es el head
        if(head==null){
            head=newNodo;
            return;
        }
        //en caso de que no este vacia la lista 
        //vamos arrecorres todos los nodos asta encntrar el que tenga la referencia(Next) en unll
        //comenzamos desde el primero
        Nodo current=head;
        while (current.next!=null) {
            current=current.next;
        }
        //se agrega el nuevo nodo en la refenrencia del ultimo nodo
        current.next=newNodo;
    }
    public boolean contains(int data){
        Nodo current=head;
        while (current!=null) {
            if(current.data==data){
                return true;
            }
             current=current.next;
        }
        return false;
    }

    public void remove(int data){
        if(head==null)return;
        
        if(head.data==data){
            head=head.next;
        }
        Nodo current=head;
        while(current.next!=null && current.next.data!=data){
            current=current.next;
        }
        if(current.next!=null){
            current.next=current.next.next;
        }
        
    }
    public void printList(){
            Nodo current=head;
            while (current!=null) {
                System.out.println(current.data);
                current=current.next;
            }
            System.out.println("null");
        }
}