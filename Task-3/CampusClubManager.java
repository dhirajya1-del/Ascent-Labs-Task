import java.util.ArrayList;
import java.util.Scanner;

class Member {

    private String name;
    private int memberId;

    public Member(String name, int memberId) {
        this.name = name;
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getRole() {
        return "Member";
    }

    public String getResponsibility() {
        return "Participates in club activities.";
    }

    public void displayDetails() {
        System.out.println("\nMember ID: " + memberId);
        System.out.println("Name: " + name);
        System.out.println("Role: " + getRole());
        System.out.println("Responsibility: " + getResponsibility());
        System.out.println("--------------------------------");
    }
}

class President extends Member {

    public President(String name, int memberId) {
        super(name, memberId);
    }

    @Override
    public String getRole() {
        return "President";
    }

    @Override
    public String getResponsibility() {
        return "Leads the club and manages activities.";
    }
}

class Treasurer extends Member {

    public Treasurer(String name, int memberId) {
        super(name, memberId);
    }

    @Override
    public String getRole() {
        return "Treasurer";
    }

    @Override
    public String getResponsibility() {
        return "Manages club funds and expenses.";
    }
}

class Volunteer extends Member {

    public Volunteer(String name, int memberId) {
        super(name, memberId);
    }

    @Override
    public String getRole() {
        return "Volunteer";
    }

    @Override
    public String getResponsibility() {
        return "Helps organize club events and activities.";
    }
}

public class CampusClubManager {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Member> members = new ArrayList<>();

        System.out.println("================================");
        System.out.println("      CAMPUS CLUB MANAGER");
        System.out.println("================================");

        System.out.print("Enter number of club members: ");
        int totalMembers = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= totalMembers; i++) {

            System.out.println("\nEnter details of Member " + i);

            System.out.print("Enter member name: ");
            String name = scanner.nextLine();

            System.out.print("Enter member ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.println("\nSelect member role:");
            System.out.println("1. President");
            System.out.println("2. Treasurer");
            System.out.println("3. Volunteer");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    members.add(new President(name, id));
                    break;

                case 2:
                    members.add(new Treasurer(name, id));
                    break;

                case 3:
                    members.add(new Volunteer(name, id));
                    break;

                default:
                    System.out.println("Invalid role! Member added as a general member.");
                    members.add(new Member(name, id));
            }
        }

        System.out.println("\n================================");
        System.out.println("       CLUB MEMBERS SUMMARY");
        System.out.println("================================");

        for (int i = 0; i < members.size(); i++) {
            members.get(i).displayDetails();
        }

        System.out.println("Total club members: " + members.size());

        scanner.close();
    }
}