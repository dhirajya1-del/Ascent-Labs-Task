import java.util.Scanner;

public class TextToolKit {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean running = true;
          
        System.out.println("-------------------------------");
        
        System.out.println("Welcome to the Text Toolkit!");

        System.out.println("------------------------------");
        

        while (running) {

            System.out.println("\nChoose an operation:");
            System.out.println("1. Count Words");
            System.out.println("2. Count Characters");
            System.out.println("3. Count Sentences");
            System.out.println("4. Count Vowels and Consonants");
            System.out.println("5. Convert to Uppercase");
            System.out.println("6. Convert to Lowercase");
            System.out.println("7. Reverse Text");
            System.out.println("8. Exit");

            System.out.print("\nEnter your choice: ");

            String choiceInput = scanner.nextLine().trim();

            int choice;

            try {
                choice = Integer.parseInt(choiceInput);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number from 1 to 8.");
                continue;
            }

            if (choice == 8) {
                running = false;
                System.out.println("Thank you for using Text Toolkit!");
                continue;
            }

            if (choice < 1 || choice > 8) {
                System.out.println("Please enter a valid choice between 1 and 8.");
                continue;
            }

            System.out.print("Enter your text: ");
            String text = scanner.nextLine();

            if (text.trim().isEmpty()) {
                System.out.println("Text cannot be empty. Please try again.");
                continue;
            }

            switch (choice) {

                case 1:
                    String[] parts = text.trim().split("\\s+");
                    int words = 0;

                    for (int i = 0; i < parts.length; i++) {
                        if (parts[i].matches(".*[a-zA-Z].*")) {
                            words++;
                        }
                    }

                    System.out.println("Total words: " + words);
                    break;

                case 2:
                    System.out.println("Total characters: " + text.length());
                    break;

                case 3:
                    String[] sentences = text.trim().split("[.!?]+");
                    int count = 0;

                    for (int i = 0; i < sentences.length; i++) {
                        if (!sentences[i].trim().isEmpty()) {
                            count++;
                        }
                    }

                    System.out.println("Total sentences: " + count);
                    break;

                case 4:
                    int vowels = 0;
                    int consonants = 0;

                    for (int i = 0; i < text.length(); i++) {
                        char ch = Character.toLowerCase(text.charAt(i));

                        if (ch >= 'a' && ch <= 'z') {
                            if ("aeiou".indexOf(ch) != -1) {
                                vowels++;
                            } else {
                                consonants++;
                            }
                        }
                    }

                    System.out.println("Vowels: " + vowels);
                    System.out.println("Consonants: " + consonants);
                    break;

                case 5:
                    System.out.println("Uppercase: " + text.toUpperCase());
                    break;

                case 6:
                    System.out.println("Lowercase: " + text.toLowerCase());
                    break;

                case 7:
                    String reversed = new StringBuilder(text).reverse().toString();
                    System.out.println("Reversed text: " + reversed);
                    break;
            }
        }

        scanner.close();
    }
}