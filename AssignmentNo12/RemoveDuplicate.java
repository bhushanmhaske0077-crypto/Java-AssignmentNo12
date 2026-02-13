//Write a program to remove duplicates from ArrayList. 
import java.util.ArrayList; 
import java.util.LinkedHashSet; 
import java.util.Scanner; 
public class RemoveDuplicate 
{ 
    public static void main(String[] args) 
    { 
 
        Scanner sc = new Scanner(System.in); 
        ArrayList<Integer> list = new ArrayList<>(); 
         ArrayList<Integer> unique = new ArrayList<>();
        System.out.print("Enter number of elements: "); 
        int no = sc.nextInt(); 
 
        System.out.println("Enter elements:"); 
        for(int i = 0; i < no; i++) 
        { 
            list.add(sc.nextInt()); 
        } 
        System.out.println("Original List: " + list); 
       for (int i = 0; i < list.size(); i++)
        {
            int value = list.get(i);

            if (!unique.contains(value)) 
            {
                unique.add(value);
            }
        }
        System.out.println("After Removing Duplicates: " + unique); 
    } 
} 
