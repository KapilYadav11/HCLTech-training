// import java.util.LinkedList;
// import java.util.List;
// public class DataLinkedList {
//     public static void main(String[] args) {
        // LinkedList<Integer> number = new LinkedList<>();
        // LinkedList<String> name = new LinkedList<>();
        // LinkedList<Double> prices = new LinkedList<>();
        // List<Integer> numbers = new LinkedList<>();

        // LinkedList<Integer> numbers = new LinkedList<>();
        // numbers.add(10);
        // numbers.add(20);
        // numbers.add(30);
        // numbers.add(1, 15);
        // numbers.addFirst(5);
        // numbers.addLast(35);
        // numbers.set(4, 45); //updating a number in the list
        // numbers.remove(1);// this help us to remove an value by using the index
        // numbers.remove(Integer.valueOf(45));// this help us to remove a particular value from the list 
        // numbers.removeFirst();
        // numbers.removeLast();
        // System.out.println("Getting a number of particular index " + numbers.get(3));
        // System.out.println("First number -> " + numbers.getFirst());
        // System.out.println("Last number -> " + numbers.getLast());
        // System.out.println(numbers);





        // LinkedList<Integer> list = new LinkedList<>();
        // list.add(10);
        // list.add(20);
        // list.add(30);
        // Peek help to return the first element without removing it
        // System.out.println("Leaning about the peek()");
        // System.out.println(list);
        // System.out.println(list.peek());
        // System.out.println(list);

        // System.out.println();

        //Poll() -> returns and remove the first element
        // System.out.println(list);
        // System.out.println(list.poll());
        // System.out.println(list);

        // System.out.println(list.size());
        // System.out.println(list.contains(20));
        // System.out.println(list.isEmpty());
        // list.clear();// list khali kar dega yeh
        // System.out.println(list);
    //}
//}


//Singly LinkedList
public class SinglyLinkedList{
    static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    Node head;//Head points to the first node

    int size = 0;//size of the linked list

    // 1. Insert at the begining
    public void insertAtBegining(int data){
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
        
        size++;
    }

    // 2. Insert at the End
    public void insertAtEnd(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            size++;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        size++;
    }
}