class LinkedList {
    private Link first = null;
 
    public LinkedList() {
    }
 
    public boolean isEmpty() {
       return this.first == null;
    }
 
    public void insertFirst(int Data) {
       Link newLink = new Link(Data);
       newLink.next = this.first;
       this.first = newLink;
    }
 
    public void insertLast(int Data) {
       Link newLink = new Link(Data);
       if (this.first == null) {
          this.first = newLink;
       } else {
          Link current;
          for(current = this.first; current.next != null; current = current.next) {
          }
 
          current.next = newLink;
       }
 
    }
 
    public Link deleteFirst() {
       Link temp = this.first;
       this.first = this.first.next;
       return temp;
    }
 
    public Link find(int key) {
       Link current;
       for(current = this.first; current.Data != key; current = current.next) {
          if (current.next == null) {
             return null;
          }
       }
 
       return current;
    }
 
    public Link delete(int key) {
       Link current = this.first;
 
       Link previous;
       for(previous = this.first; current.Data != key; current = current.next) {
          if (current.next == null) {
             return null;
          }
 
          previous = current;
       }
 
       if (current == this.first) {
          this.first = this.first.next;
       } else {
          previous.next = current.next;
       }
 
       return current;
    }
 
    public void displayList() {
       System.out.println("List(first-->last):");
 
       for(Link current = this.first; current != null; current = current.next) {
          current.displayLink();
       }
 
       System.out.println("");
    }
 }

public class LagiLagi {
    public static void main(String[] args) {
        LinkedList theList = new LinkedList();
        theList.insertFirst(22);
        theList.insertFirst(44);
        theList.insertFirst(66);
        theList.insertFirst(88);
        theList.displayList();
  
        Link f;
        while(!theList.isEmpty()) {
           f = theList.deleteFirst();
           System.out.print("Deleted ");
           f.displayLink();
           System.out.println("");
        }
  
        theList.displayList();
        theList.insertFirst(33);
        theList.insertFirst(55);
        theList.insertFirst(77);
        theList.insertFirst(88);
        theList.displayList();
        f = theList.find(77);
        if (f != null) {
           System.out.println("ketemu..." + f.Data);
        } else {
           System.out.println("link tidak ditemukan");
        }
  
        Link d = theList.delete(88);
        if (d != null) {
           System.out.println("hapus link dengan key " + d.Data);
        } else {
           System.out.println("link tidak ditemukan");
        }
  
        theList.displayList();
     }
}
