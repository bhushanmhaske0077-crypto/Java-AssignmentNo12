
//Write a program to merge two ArrayLists. 
import java.util.ArrayList; 
import java.util.Scanner; 
public class MergeArrayList
{ 
    public static void main(String[] args) 
    { 
        Scanner sc = new Scanner(System.in); 
 
        ArrayList<Integer> list1 = new ArrayList<>(); 
        ArrayList<Integer> list2 = new ArrayList<>(); 
 
        System.out.print("Enter number of elements in first list: "); 
        int no1 = sc.nextInt(); 
 
        System.out.println("Enter the  elements :");

        for(int i = 0; i < no1; i++) 
        { 
            list1.add(sc.nextInt()); 
        } 
        System.out.print("Enter number of elements in second list: "); 
        int no2 = sc.nextInt(); 
 
        System.out.println("Enter the elements :"); 
        for(int i = 0; i < no2; i++) 
        { 
            list2.add(sc.nextInt()); 
        } 
        System.out.println("First List: " + list1); 
        System.out.println("Second List: " + list2); 
        list1.addAll(list2); 
        System.out.println("Merge List: " + list1); 

    } 
}