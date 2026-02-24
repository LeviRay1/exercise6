import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        testInt();
        testDouble();
        testString();


    }

    static void testInt() {
        while (true) {
            try {
                System.out.println("Please enter an Integer");
                int num1 = Integer.parseInt(input.nextLine());
                break;
            } catch (Exception e) {
                System.out.println("Please enter a valid Integer");
            }
        }

    }

    static void testDouble() {
        while (true) {
            try {
                System.out.println("Please enter a Double");
                double num1 = Double.parseDouble(input.nextLine());
                break;
            } catch (Exception e) {
                System.out.println("Please enter a valid Double");
            }
        }
    }

    static boolean isInt(String givenInput) {
        try {
            Integer.parseInt(givenInput);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    static boolean isDouble(String givenInput) {
        try {
            Double.parseDouble(givenInput);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    static void testString() {
        while (true) {
            System.out.println("Please enter a String");
            String input1 = input.nextLine();
            boolean intAnswer = isInt(input1);
            boolean doubleAnswer = isDouble(input1);
            if (intAnswer && doubleAnswer) {
                System.out.println("Please enter a valid String");
            }
            if (!intAnswer && !doubleAnswer) {
                System.out.println("You entered valid String!");
                break;
            }
        }

    }

}

