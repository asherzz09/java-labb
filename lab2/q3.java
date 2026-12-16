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

        int x = sc.nextInt();
        int p = sc.nextInt();

        Node temp = head;

        for(int i =0; i<p; i++){
            temp = temp.next;
        }

        Node newNode = new Node(x);

        newNode.prev = temp;
        newNode.next = temp.next;

        if(temp.next!=null){
            temp.next.prev = newNode;
        }
        else{
            tail = newNode;
        }

        temp.next = newNode;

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
        sc.close();
    }
}
