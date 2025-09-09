import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        //take the input when the user press the x or X:
        int ans = 0;
        while(true){
            System.out.print("enter the operator:");
        char op = in.next().trim().charAt(0);
        if(op == '+' || op == '-' || op == '*' || op == '/' || op == '%') {
            //take a 2 number form the user :
            System.out.print("enter the number 1 :");
            int num1 = in.nextInt();
            System.out.print("enter the number 2 :");
            int num2 = in.nextInt();

            if (op == '+'){
                ans = num1 + num2;
            }
            if (op == '-'){
                ans = num1 - num2;
            }
            if (op == '*'){
                ans = num1 * num2;
            }
            if (op == '/'){
                if(num2 != 0){
                    ans = num1 / num2;
                }
            }
            if (op == '%'){
                ans = num1 % num2;
            }
            if(op == '%'){
                ans = num1 % num2;
            }
          }else if(op == 'x' || op == 'X'){
            break;
        }else {
            System.out.println("Invalid input");
        }
            System.out.println(ans);
        }
    }
}
