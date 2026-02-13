//Write a program to reverse a LinkedList. 
import java.util.LinkedList; 
import java.util.Iterator; 
import java.util.Scanner; 
public class ReversLinkList
{ 
    public static void main(String[] args) 
    { 
        Scanner sc = new Scanner(System.in); 
        LinkedList<Integer> list = new LinkedList<>(); 
 
        System.out.print("Enter number of elements: "); 
        int no = sc.nextInt(); 
 
        System.out.println("Enter elements:"); 
        for(int i = 0; i < no; i++) 
        { 
            list.add(sc.nextInt()); 
        } 
        System.out.println("Original List: " + list); 
 
        System.out.print("Reversed List: "); 
        Iterator<Integer> itr = list.descendingIterator(); 
 
        while(itr.hasNext()) 
        { 
            System.out.print(itr.next() + " "); 
        } 
    } 
} 
