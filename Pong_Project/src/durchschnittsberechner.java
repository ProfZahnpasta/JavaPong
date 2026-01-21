import java.util.Scanner;

public class durchschnittsberechner {
    public static void main(String[] args) {
        int user_input_num1 = 0;
        int user_input_num2 = 0;
        int user_input_num3 = 0;
        int user_input_num4 = 0;
        boolean errorr = false;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Von welchen Zahlen willst du den Durchschnitt haben? ");
        try {
            user_input_num1 = scanner.nextInt();
            user_input_num2 = scanner.nextInt();
            user_input_num3 = scanner.nextInt();
            user_input_num4 = scanner.nextInt();
        }
        catch(Exception error) {
            System.out.println("Gebe eine Zahl an.");
            errorr = true;

        }
        if (errorr == false) {
            int nums[] = {user_input_num1, user_input_num2, user_input_num3, user_input_num4};
            float average, sum = 0;

            int length = nums.length;
            for (int num : nums) {
                sum += num;
            }

            average = sum / length;

            System.out.println("Durchschnitt: " + average);
        }
    }
}