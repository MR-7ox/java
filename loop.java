import java.util.Scanner; //import java.util.Scanner;


public class loop {
    public static  void main (String args[])
    {
       Scanner sc = new Scanner(System.in);
       int age = sc.nextInt();
       String name = sc.next();
       sc.nextLine(); // consume the newline character after nextInt() and next()
       String Address = sc.nextLine(); 

       if (age > 18)
        {
            System.out.println(name + " is good");
        }
        else
        {
            System.out.println(name + "\t is not  good");
        }

         
    }
    
}
