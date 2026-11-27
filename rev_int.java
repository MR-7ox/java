import java.util.Scanner;

public class rev_int
{
    public static void main(String args [])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no");
        
        int n = sc.nextInt();
        
        sc.close();
        
        int num = 0;
        int r = 0 ; 
        while(n > 0)
        {
            r = n % 10;
            num = num*10 + r;
            n = n /10;
        }
        System.out.println("rev = "+num);
    
    }
}