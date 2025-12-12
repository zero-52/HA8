package h2;

public class SimpleList {
    public Node head;

    public SimpleList (){
        this.head = new Node(Integer.MIN_VALUE);
        this.head.next = null;
    }

    public Node getFirst(){
        return head.next;
    }

    public Node getLast() {
        if (head.next == null){
            return null;
        }
        Node currentValue = head;
       while (currentValue.next != null){
           currentValue = currentValue.next;
       }
       return currentValue;
    }

    public void append (int newValue){
        Node newNode = new Node(newValue);
        Node last = getLast();
        if (last == null){
            head.next = newNode;
        }
        else {
            last.next = newNode;
        }

    }

    public Node findFirst (int value){
       Node current = head.next;
       while (current != null){
           if (current.value == value){
               return current;
           }
           current = current.next;
       }
       return null;
    }

    public boolean insertAfter (int preValue, int newValue){
        Node preNode = findFirst (preValue);
        if (preNode == null) {
            return false;
        }
        Node newNode = new Node (newValue);
        newNode.next = preNode.next;
        preNode.next = newNode;
        return true;

    }

    public boolean delete (int value){
        Node preV = head;
        Node current = head.next;

        while (current != null){
            if (current.value == value){
                preV.next = current.next;
                return true;
            }
            preV = current;
            current = current.next;
        }

        return false;


    }
}
