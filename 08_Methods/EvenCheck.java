/**
 * EvenCheck
 */
import java.util.Scanner;
public class EvenCheck {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in) ;
        if(iseven(6)){
            System.out.println("IS EVEN");

        }else{
            System.out.println("IS ODD");
        }
    }

    static boolean iseven(int number){
        if(number%2==0){
            return true ;
        }else {
            return false ;
        }
    }
}