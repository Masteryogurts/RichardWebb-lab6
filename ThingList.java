//creating a list
import java.util.*;
public class ThingList {

    //create a node class for our Nodes that hold the data and the next pointer
    private class Node{
        Thing data;
        Node next;

        //create simple constructor for our node, else we cant really use it :| point it towards the class Yhong we made earlier
        Node (Thing t) {
            data = t;
            next = null;
        }
    }

    private Node head; //create the head privatising everything for purposes of encapsulation

    //now create our standard linked list methods (add)
    public void addThing(Thing t) {
        Node newnode = new Node(t);
        newnode.next = head;
        head = newnode;
    }

    //unlike standard methods we need to add some sort of move and print methods for this

    public void moveAll(Random rand) {
        Node current = head; //create a current tracker to move through Llist

        while (current != null) {
            current.data.maybeTurn(rand);//use the methods described in lab tester for this
            current.data.step(); //move it using our movement method we created in thing
            current = current.next;
        }
    }

    //now just create some method to print it so its easier inside the actual dotChaser
    public void printAll() {
        Node current = head;
        while (current != null){
            System.out.println(current.data.toString());//use to string since data is not a string
            current = current.next;
        }
    }
}