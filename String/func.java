import java.util.Scanner;

public class func
{
    public static void main (String args[])
    {

        Scanner sc = new Scanner(System.in);

        String str = sc.next();

        for(int i = 0; i < str.length();i++)
        {
            System.out.println(str.charAt(( i )));
        }

        System.out.println(str.toUpperCase());
        System.out.println(str.toLowerCase());

        String str2 = "Hello";

        System.out.println(str.equals(str2));
        


        
}
}