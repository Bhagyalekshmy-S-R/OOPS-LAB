import java.util.Scanner;

class ReverseNumber{
          int reverse(int n ){
                    int rev=0;
                    while (n!=0){
                          rev=rev*10 +(n%10);
                          n=n/10;
                        }
                return rev;
}
 
public static void main(String[] args){
                 System.out.print("Enter the number ");

                Scanner sc =new Scanner(System.in);
                int n = sc.nextInt();

              ReverseNumber obj = new ReverseNumber();
              System.out.print("Reversed Number is ");

              System.out.println(obj.reverse(n));
}
}
   








