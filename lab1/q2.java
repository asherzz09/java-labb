//asherz09
import java.util.*;
class Main{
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

        for(int i = 0; i<n; i++){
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
        int y = sc.nextInt();

        Node newHead = new Node(x);

        newHead.next = head;

        if(head!=null){
            head.prev = newHead;
        } 
        else{
            tail = newHead;
        }

        head = newHead;

        Node newTail = new Node(y);

        newTail.prev = tail;

        if(tail!=null){
            tail.next = newTail;
        } 
        else{
            head = newTail;
        }

        tail = newTail;

        Node temp = head;

        while(temp!=null){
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
