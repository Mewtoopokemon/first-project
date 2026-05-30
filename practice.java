import java.util.*;

public class practice {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    
    ArrayList<Integer> list = new ArrayList<>();
    System.out.print("Enter the number of elements:");
    int n = sc.nextInt();
    for(int i=0; i<n; i++){
        System.out.print("Enter index "+(i)+":");
        int element = sc.nextInt();
        list.add(element);
    }
    System.out.println("The elements in the list are: "+list);
    sc.close();
    }
}