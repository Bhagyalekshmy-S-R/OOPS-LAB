import java.util.Scanner;

class NumberSum {
          
         long numberSum(long n){
                 return ( n * (n + 1))/2;
}

public static void main(String[] args){
           System.out.print("Enter the  limiting number ");

           Scanner sc = new Scanner(System.in);
           long n = sc.nextLong();

           NumberSum obj = new NumberSum();
           System.out.print("The sum of numbers is:");
           System.out.println(obj.numberSum(n));
}
}