import java.util.Scanner;

public class VoteEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int age = sc.nextInt();
        boolean citizen = sc.nextBoolean(); // true/false

        if(age >= 18 && citizen)
            System.out.println("Eligible to vote");
        else
            System.out.println("Not eligible");
    }
}
