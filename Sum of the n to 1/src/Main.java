//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static int sum(int n){
        if(n == 1){
            return 1;
        }
        int result = n + sum(n - 1);
        return result;
    }
    public static int calculateFactorial(int n){
        if(n == 0 || n == 1){
            return 1;
        }
        int fact = n * calculateFactorial(n - 1);
        return fact;
    }


    public static void main(String[] args) {
       // System.out.println(sum(4));
        System.out.println(calculateFactorial(5));

    }
}