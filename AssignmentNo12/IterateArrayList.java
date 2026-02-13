
//Write a program to iterate ArrayList using Iterator. 
import java.util.ArrayList; 
import java.util.Iterator; 
import java.util.Scanner; 
public class IterateArrayList 
{ 
    public static void main(String[] args)
    { 
 
        Scanner sc = new Scanner(System.in); 
        ArrayList<Integer> list = new ArrayList<>(); 
 
        System.out.print("Enter number of elements: "); 
        int no = sc.nextInt(); 
 
        System.out.println("Enter elements:"); 
        for(int i = 0; i < no; i++) 
        { 
            list.add(sc.nextInt()); 
        } 
        System.out.println("Elements in ArrayList:"); 
 
        Iterator<Integer> itr = list.iterator(); 
 
        while(itr.hasNext()) 
        { 
            System.out.println(itr.next()); 
        } 
    } 
}