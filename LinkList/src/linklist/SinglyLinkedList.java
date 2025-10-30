/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package linklist;

/**
 *
 * @author Ngoc Tan
 */
public class SinglyLinkedList {

    ListNode head;
    ListNode tail;
    static int size;

    public SinglyLinkedList() {
        head = tail = null;
        size = 0;
    }

    public void addFirst(int data) {
        ListNode newNode = new ListNode(data);

        if (head == null) { //TH1: LL null 
            head = tail = newNode;
        } else { //LL not null
            newNode.next = head;
            head = newNode;
        }
        size++;
    }

    public void addLast(int data) {

        ListNode newNode = new ListNode(data);
        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    public void add(int data, int position) {
        
        if(position ==0){
            addFirst(data);
            return;
        }else if(position == size-1 ){
            addLast(data);
            return;
        }else if(position > size || position < 0){
            System.out.println("Invalid position");
            return;
        }        
        
        
        ListNode newNode = new ListNode(data);
        
        int cout = 0;

        ListNode temp = head;
        ListNode preTemp = null;
        
        while(cout != position){
            preTemp = temp;
            temp = temp.next;           
        }
        
        preTemp.next = newNode;
        newNode.next = temp;
        size++;
    }
    
    public void removeFirst(){
        if(head == null){
            System.out.println("LinkedList is empty");
            return;
        }
        if(size == 0){
            head = tail = null;
        }
        head = head.next;
        size--;
    }
    
    public void removeLast(){
        if(head == null){
            return;
        }
        if(size == 0){
            tail = head = null;
            return;
        }
        ListNode temp = head;
       while(temp.next != tail){
           temp = temp.next;
       }
       tail = temp;
       size--;      
                  
    }
    
    public void remove(int position){
        
        if(position == 0){
            removeFirst();
            return;
        }else if(position == size-1){
            removeLast();
            return;
        }else if(position > size || position < 0){
            System.out.println("Invalid position");
            return;
        }         
        
        int count = 0;
        ListNode temp = head;
        ListNode preTemp = null;
            
        while(count != position){
            preTemp = temp;
            temp = temp.next;
            count++;
        }
        preTemp = temp.next;
        size--;
        
    }
    

    public static void main(String[] args) {
         
        SinglyLinkedList sll = new SinglyLinkedList();
        sll.addFirst(5);
        sll.addFirst(15);
        sll.addFirst(20);
        sll.addFirst(25);
        sll.addFirst(30);
    
    }
}
