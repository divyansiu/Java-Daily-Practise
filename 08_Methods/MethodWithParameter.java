import java.util.Scanner;

public class MethodWithParameter {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        printSquare(5);
        
    in.close();
    }
    static void printSquare(int n){
        System.out.println("Square of "+n+" : "+n*n);
    }
}