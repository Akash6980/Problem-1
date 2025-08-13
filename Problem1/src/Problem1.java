import java.util.Scanner;

class Problem1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        sc.nextLine(); 

        String operation = sc.nextLine().trim().toLowerCase();
        
        if (operation.equals("addition")) {
            System.out.println(Add(a, b));
        } else if (operation.equals("subtraction")) {
            System.out.println(Sub(a, b));
        } else if (operation.equals("multiplication")) {
            System.out.println(Multi(a, b));
        } else if (operation.equals("division")) {
            if (b == 0) {
                System.out.println("Error: Division by zero");
            } else {
                System.out.println(Div(a, b));
            }
        } else {
            System.out.println("Operation is invalid");
        }
    }

    public static double Add(double a, double b) {
        return a + b;
    }
    public static double Sub(double a, double b) {
        return a - b;
    }
    public static double Multi(double a, double b) {
        return a * b;
    }
    public static double Div(double a, double b) {
        return a / b;
    }
}
