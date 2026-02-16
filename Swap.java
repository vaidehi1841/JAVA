import java.util.Scanner;
public class Swap{
    public static void main(String[] args){
        int num1 = 0, num2= 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two number: ");
        num1= sc.nextInt();
        num2= sc.nextInt();
        System.out.println("originally, num1 is "+ num1 + " and num2 is "+ num2);

        swap(num1, num2);
        
    }
    public static void swap(int n1, int n2){
        int temp = n1;
        n1 = n2;
        n2 = temp;
        System.out.println("n1 is "+ n1+ "and n2 is "+n2);
    }

}