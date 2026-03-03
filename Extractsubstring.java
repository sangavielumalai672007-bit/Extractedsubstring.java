import java.util.Scanner;

public class ExtractStringProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a String:");
        String str = sc.nextLine();

        System.out.println("Enter Starting Index:");
        int start = sc.nextInt();

        System.out.println("Enter Ending Index:");
        int end = sc.nextInt();

        if(start >= 0 && end <= str.length() && start < end) {
            String result = str.substring(start, end);
            System.out.println("Extracted String: " + result);
        } else {
            System.out.println("Invalid Index Values!");
        }

        sc.close();
    }
}