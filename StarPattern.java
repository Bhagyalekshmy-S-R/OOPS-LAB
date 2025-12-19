import java.util.Scanner;

class StarPattern {
 
    void printStars(int n){
     
      for(int i=0;i<n;i++){
              System.out.print("*");
                }
         System.out.println();

       for(int i=0;i<n;i++){
              System.out.println("*");
                }
}

public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();

StarPattern obj= new StarPattern();
obj.printStars(n);

}

}