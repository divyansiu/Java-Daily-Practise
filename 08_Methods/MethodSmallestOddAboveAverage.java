import java.util.Scanner;

public class MethodSmallestOddAboveAverage {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter Number of Integer you want in an Array : ");
        int n = in.nextInt();
        int[] arr = new int[n];
        for(int i = 0 ; i < n ; i++){
            System.out.print("Enter the number : ");
            arr[i] = in.nextInt();
        }
        if(aboveAverageSmallestOdd(arr) != -1){
            System.out.println("Average : "+calculateAverage(arr));
            System.out.println("Smallest Odd element Strictly Greater than average is : "+aboveAverageSmallestOdd(arr));
        }else{
            System.out.println("No Smallest odd greater than average number exist.");
        }

        for(int i = 100 ; i > 0 ; i--){
            System.out.println("Number : "+i);
        }
        
    in.close();
    }

    static boolean isOdd(int n){
        if(n%2==0){
            return false;
        }else{
            return true;
        }
    }

    static double calculateAverage(int[] arr){
        int sum = 0;
        for(int i = 0 ; i<arr.length ; i++){
            sum+=arr[i];
        }
        double average = (double) sum / arr.length ;
        return average ;
    }

    static int aboveAverageSmallestOdd(int[] arr){
        boolean found = false ;
        int smallest = 0 ;
        
        double avg = calculateAverage(arr);
        for(int i = 0 ; i<arr.length ; i++){
            if(isOdd(arr[i])){
                if(arr[i]<=smallest && arr[i]>avg){
                    smallest = arr[i];
                    found = true ;
                }
            }
        }
        if(found){
            return smallest ;
        }else{
            return -1 ;
        }
        
    }


}

