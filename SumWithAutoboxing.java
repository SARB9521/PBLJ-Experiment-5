import java.util.*;

public class SumWithAutoboxing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.println("Enter integers (type 'done' to finish):");
        while (true) {
            String input = sc.next();
            if (input.equalsIgnoreCase("done")) break;

            // String parsing and Autoboxing
            Integer num = Integer.parseInt(input); 
            numbers.add(num); // Autoboxing: int -> Integer
        }

        int sum = 0;
        // Enhanced for-loop with Unboxing
        for (Integer n : numbers) {
            sum += n; // Unboxing: Integer -> int
        }

        System.out.println("Total Sum = " + sum);
        sc.close();
    }
}
