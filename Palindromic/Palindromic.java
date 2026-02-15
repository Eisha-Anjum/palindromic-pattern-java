import java.util.Scanner;
        public class Palindromic{
        public static void main(String args[]){

      Scanner sc = new Scanner(System.in);

      System.out.print("Please Enter a positive integer: ");
        int number = sc.nextInt();

      while(number<0){
               System.out.print("Number can't be Negative. Please enter again: ");
               number = sc.nextInt();
      }

      for(int i = 0; i<=number; i++){
           for(int s = 1; s<=number-i; s++){
                System.out.print(" ");
           }
           for(int j=1 ; j<=i; j++){
                System.out.print((char)('A'+i-1 + j-1));
           }
           for(int j = i-1; j>=1; j--){
                System.out.print((char)('A'+i-1 + j-1));
           }
            System.out.println();
       }

    }  
   }
