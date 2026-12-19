import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Task 1
        StringBuilder sb1 = new StringBuilder();
        sb1.append("Java");
        sb1.append(" ");
        sb1.append("is");
        sb1.append(" ");
        sb1.append("fun");
        System.out.println(sb1.toString());

        // Task 2
        StringBuilder sb2 = new StringBuilder("I love programming");
        sb2.insert(7, "Java ");
        System.out.println(sb2.toString());

        // Task 3
        StringBuilder sb3 = new StringBuilder("Hello beautiful world");
        sb3.delete(6, 16);
        System.out.println(sb3.toString());

        // Task 4
        StringBuilder sb4 = new StringBuilder("I like Pythin");
        sb4.setCharAt(11, 'o');
        System.out.println(sb4.toString());

        // Task 5
        System.out.print("Enter word: ");
        String word = sc.nextLine();
        StringBuilder sb5 = new StringBuilder(word);
        sb5.reverse();
        System.out.println("Original: " + word);
        System.out.println("Reversed: " + sb5.toString());

        // Task 6
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        sc.nextLine();
        if (n < 1) {
            System.out.println("Invalid number.");
        } else {
            StringBuilder sb6 = new StringBuilder();
            for (int i = 1; i <= n; i++) {
                sb6.append(i);
                if (i < n) {
                    sb6.append(", ");
                }
            }
            System.out.println("Result: " + sb6.toString());
        }

        // Task 7
        System.out.print("Enter sentence: ");
        String text7 = sc.nextLine();
        StringBuilder sb7 = new StringBuilder(text7);
        for (int i = 0; i < sb7.length(); i++) {
            if (sb7.charAt(i) == ' ') {
                sb7.deleteCharAt(i);
                i--;
            }
        }
        System.out.println("Result: " + sb7.toString());

        // Task 8
        System.out.print("Enter text: ");
        String text8 = sc.nextLine();
        StringBuilder sb8 = new StringBuilder(text8);
        for (int i = 0; i < sb8.length(); i++) {
            char ch = sb8.charAt(i);
            if (ch >= '0' && ch <= '9') {
                sb8.setCharAt(i, '*');
            }
        }
        System.out.println("Result: " + sb8.toString());

        // Task 9
        StringBuilder sb9 = new StringBuilder("Hello");
        int choice = 0;
        while (choice != 6) {
            System.out.println("\n===== TEXT EDITOR =====");
            System.out.println("1. Append text");
            System.out.println("2. Insert text");
            System.out.println("3. Delete character");
            System.out.println("4. Reverse text");
            System.out.println("5. Show text");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter text to append: ");
                String add = sc.nextLine();
                sb9.append(add);
            } else if (choice == 2) {
                System.out.print("Enter position (0 to " + sb9.length() + "): ");
                int pos = sc.nextInt();
                sc.nextLine();
                if (pos >= 0 && pos <= sb9.length()) {
                    System.out.print("Enter text to insert: ");
                    String ins = sc.nextLine();
                    sb9.insert(pos, ins);
                } else {
                    System.out.println("Invalid position.");
                }
            } else if (choice == 3) {
                if (sb9.length() == 0) {
                    System.out.println("Text is empty.");
                } else {
                    System.out.print("Enter index to delete (0 to " + (sb9.length() - 1) + "): ");
                    int idx = sc.nextInt();
                    sc.nextLine();
                    if (idx >= 0 && idx < sb9.length()) {
                        sb9.deleteCharAt(idx);
                    } else {
                        System.out.println("Invalid index.");
                    }
                }
            } else if (choice == 4) {
                sb9.reverse();
                System.out.println("Text reversed.");
            } else if (choice == 5) {
                System.out.println("Current text: " + sb9.toString());
            } else if (choice == 6) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid option.");
            }
        }

        // Task 10
        String[] names = new String[3];
        int[] ages = new int[3];
        int[] grades = new int[3];
        int sum = 0;

        for (int i = 0; i < 3; i++) {
            System.out.println("\nStudent " + (i + 1) + ":");
            System.out.print("Name: ");
            names[i] = sc.nextLine();

            System.out.print("Age: ");
            ages[i] = sc.nextInt();

            int grade = -1;
            while (grade < 0 || grade > 100) {
                System.out.print("Grade (0-100): ");
                grade = sc.nextInt();
                if (grade < 0 || grade > 100) {
                    System.out.println("Invalid grade. Enter a number between 0 and 100.");
                }
            }
            grades[i] = grade;
            sum += grade;
            sc.nextLine();
        }

        StringBuilder report = new StringBuilder();
        report.append("\n===== STUDENT REPORT =====\n");
        for (int i = 0; i < 3; i++) {
            report.append(i + 1)
                    .append(". ")
                    .append(names[i])
                    .append(" | Age: ")
                    .append(ages[i])
                    .append(" | Grade: ")
                    .append(grades[i])
                    .append("\n");
        }
        double average = sum / 3.0;
        report.append(String.format("Average grade: %.2f", average));
        System.out.println(report.toString());

        sc.close();
    }
}