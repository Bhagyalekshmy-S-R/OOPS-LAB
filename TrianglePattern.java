import java.util.Scanner;


class TrianglePattern {  

    void printTriangle(){
       
            int rows=5;
            

            

for(int i = 1;i<=rows;i++){
         for( int j= 1;j<=i;j++){
            System.out.print("*");
}
       System.out.println();
}
}

public static void main(String[] args){
        
                 TrianglePattern obj = new TrianglePattern();
        obj.printTriangle();
}
}