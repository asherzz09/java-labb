//asherz09
import java.util.*;
class Main {
    static class Node{
        int data;
        Node prev, next;

        Node(int data){
            this.data = data;
            prev = null;
            next = null;
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Node head = null;
        Node tail = null;

        for(int i =0; i<n; i++){
            int val = sc.nextInt();

            Node newNode = new Node(val);

            if(head==null){
                head = newNode;
                tail = newNode;
            }
            else{
                newNode.prev = tail;
                tail.next = newNode;
                tail = newNode;
            }
        }

        int k = sc.nextInt();

        Node temp = head;

        for(int i =1; i<k; i++){
            temp = temp.next;
        }

        if(temp.prev!=null){
            temp.prev.next = temp.next;
        }
        else {
            head = temp.next;
        }

        if(temp.next!=null){
            temp.next.prev = temp.prev;
        }
        else {
            tail = temp.prev;
        }

        if(head==null){
            System.out.println("Empty");
        }
        else{
            temp = head;

            while (temp!=null){
                System.out.print(temp.data + " ");
                temp = temp.next;
            }

            System.out.println();

            temp = tail;

            while(temp!=null){
                System.out.print(temp.data + " ");
                temp = temp.prev;
            }
        }
        sc.close();
    }
}
