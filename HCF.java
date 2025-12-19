import java.util.Scanner;

class HCF {
          
         int findHCF(int a, int b){
             while(b!=0){
                  int temp =b ;
                  b=a%b;
                  a = temp;
            }
               return a;
} 
    
public static void main(String[] args){
                Scanner sc = new Scanner(System.in);
                int a = sc.nextInt();
                 int b = sc.nextInt();
       HCF obj= new HCF();
       System.out.println(obj.findHCF(a,b));
}
}