import java.util.Scanner;

public class Tabuada {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome");

        while (true){

            System.out.println("Enter an integer to see its multiplication table: ");
            int number = scanner.nextInt();
            System.out.println(number);

            for (int i = 1; i <= 10; i++) {
                System.out.println(number + "x" + i + "=" + number * i );
            }

            System.out.println("Do you want to see a new number? (s/n) ");
            var ans = scanner.next();

            if (ans.equalsIgnoreCase("s")) {
                continue;
            }
            else{
                System.out.println("Ok, ending...");
                break;
            }


        }

        scanner.close();
    }
}
