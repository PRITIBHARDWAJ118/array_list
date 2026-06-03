import java.util.ArrayList;
import java.util.*;
public class start_of_array_list{
    public static void main(String[] args) {
        ArrayList<Integer> list= new ArrayList<>();
        //add
        System.out.println("Add operation");
        list.add(1);
        list.add(2);
       // System.out.println(list);
        list.add(3);
        System.out.println(list);
        //get
         System.out.println("get operation");
        System.out.println(list.get(2));
        //remove 
         System.out.println("remove operation");
        list.remove(2);
        System.out.println(list);
        //set 
         System.out.println("set operation");
        list.set(1,10);
        System.out.println(list);
        // contains 
         System.out.println("contains operation");
        System.out.println(list.contains(2));
        //list add 
         System.out.println("list add operation");
        list.add(2,10);
         System.out.println(list);
    }
}