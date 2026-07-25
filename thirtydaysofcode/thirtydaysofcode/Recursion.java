package thirtydaysofcode;
//a funtion that calls itself 
public class Recursion {
        public static int Summation(int n) {
            //base case : WE ARE AT THE END
            if (n <= 0) {
                return 0;
            }
            //recursive case: KEEP GOING
            else {
                return n + Summation(n - 1); 
            }
        }
        static int Factorial(int n){
            if(n <= 1){
                return 1;
            }
            else {
                return n*Factorial(n-1);
            }
        }
        static int Exponentiation(int n, int p){
            if(p<=0){
                return 1;
            }
            else{
                return n*Exponentiation(n, p-1);
            }
        } 
        static void printNumbers(int n) {
          if( n == 0 ){
           return;
        }  
        System.out.println(n);
        printNumbers(n-1);  
        }

        public static void main(String[] args) {
            System.out.println(Summation(3)); 
            System.out.println(Factorial(6)); 
            System.out.println(Exponentiation(5,3)); 
            printNumbers(5);
        }
    }
