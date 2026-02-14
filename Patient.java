import java.util.*;
public class Patient {
    public static void main(String[] args) {
         linkedlist ll = new linkedlist();
        method(ll);
    }

    public static void method(linkedlist ll) {
       
        System.out.println("CHOOSE OPTION");
        System.out.println("1-> FOR APPOINTMNET");
        System.out.println("2->DOCTOR");
        System.out.println("3->EXIT !");

        Scanner sc = new Scanner(System.in);
        System.out.print("Choose Option = ");
   
   
        int opt = sc.nextInt();
        if (opt == 1) {
            Scanner y = new Scanner(System.in);
            System.out.print("Enter Your Name = ");
            String data = y.nextLine();
            ll.newpatient(data);
            ll.display();
            System.out.println();
            method(ll);
        } else if (opt == 2) {
            ll.doctor();
            ll.display();
            System.out.println();
            method(ll);
        } else if (opt == 3) {
            System.out.println("Exit !");

        } else {
            System.out.println("Invalid input");
        }
    }

}

class Node {
    String data;
    Node next;

    Node(String data) {
        this.data = data;
    
    }
}

class linkedlist {
    Node head;
    Node tail;

    void newpatient(String val) {
        Node temp = new Node(val);
        
        Patient p = new Patient();
    
        if (head == null) {
            head = temp;
            tail = temp;
        } else {
            tail.next = temp;
            tail = temp;
        }
    }

    void doctor() {

        if (head == null) {
            System.out.println(" =>> NO PATIENT!");
        } else {
            head = head.next;
            System.out.println("Appointment Done !");
        }
    }

    void display() {
        Node temp = head;
        if (head == null) {
          //  System.out.println("List is Empty !");
        } else {
            while(temp != null){
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
         System.out.print("Null");
    }
      
    }
    
}

