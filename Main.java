// Main.java
// ------------------------------------------------------------------------------------
// ROLE: A driver that repeatedly asks the user which type of student to create.
//       Demonstrates a while-loop with Scanner input, object construction based on
//       user choice, constructor overloading, and polymorphic display at the end.
//
// IMPORTANT CHANGES FOR WEEK 5 LEVEL:
//  - Uses a simple fixed-size array of Student.
//
//  - All blocks expanded with end-of-block comments.
// ------------------------------------------------------------------------------------

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // ------------------------------------------------------------
        // Storage for created objects:
        // We use a simple fixed-size array of Student references.
        // MAX size is arbitrary for demo; adjust as needed.
        // ------------------------------------------------------------
        final int MAX = 100;
        Student[] roster = new Student[MAX];
        int count = 0; // how many students we have stored

        // Scanner reads from standard input (the console).
        // We consistently use nextLine() to avoid newline issues.
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CSC 222: Student Creator ===");
        System.out.println("Type 'student'   to add a Student");
        System.out.println("Type 'workstudy' to add a WorkStudyStudent");
        System.out.println("Type 'scholarship' to add a ScholarshipStudent");
        System.out.println("Type 'quit'      to stop and display all entries");
        System.out.println("----------------------------------------------");

        // -----------------------------
        // Main input loop (while true)
        // -----------------------------
        while (true) {

            String choice = prompt(sc, "Enter type (student/workstudy/quit): ").toLowerCase();

            if (choice.equals("quit")) {
                // exit loop, then display all entries
                break;
            } // end if quit

            if (choice.equals("student")) {
                // -----------------------------------
                // Gather Student fields
                // -----------------------------------
                String name = prompt(sc, "Name: ");
                String major = prompt(sc, "Major: ");
                String email = prompt(sc, "Email: ");
                String phone = prompt(sc, "Phone (or press Enter for default): ");

                Student s;

                if (phone.isEmpty()) {
                    // use overloaded 3-arg constructor (defaults phone)
                    s = new Student(name, major, email);
                } else {
                    // use full 4-arg constructor
                    s = new Student(name, major, email, phone);
                } // end if/else phone empty

                if (count < MAX) {
                    roster[count] = s;
                    count = count + 1;
                    System.out.println("Added Student.\n");
                } else {
                    System.out.println("Roster is full. Cannot add more entries.\n");
                } // end if space left
            } // end if student
            else if (choice.equals("workstudy")) {
                // -----------------------------------
                // Gather common (Student) fields
                // -----------------------------------
                String name = prompt(sc, "Name: ");
                String major = prompt(sc, "Major: ");
                String email = prompt(sc, "Email: ");
                String phone = prompt(sc, "Phone (or press Enter for default): ");

                // -----------------------------------
                // Gather WorkStudy-specific fields
                // -----------------------------------
                String hireDate = prompt(sc, "Hire Date (e.g., 2025-02-01): ");
                String supervisor = prompt(sc, "Supervisor: ");
                double payRate = promptDouble(sc, "Pay Rate (e.g., 12.50): ");

                WorkStudyStudent ws;

                if (phone.isEmpty()) {
                    // constructor that chains to Student(name, major, email)
                    ws = new WorkStudyStudent(name, major, email, hireDate, supervisor, payRate);
                } else {
                    // full constructor including phone
                    ws = new WorkStudyStudent(name, major, email, phone, hireDate, supervisor, payRate);
                } // end if/else phone empty

                if (count < MAX) {
                    roster[count] = ws; // stored as Student reference (polymorphism)
                    count = count + 1;
                    System.out.println("Added WorkStudyStudent.\n");
                } else {
                    System.out.println("Roster is full. Cannot add more entries.\n");
                } // end if space left
            } // end else if workstudy

            //logic for scholarship student
            else if (choice.equals("scholarship")) {
                // -----------------------------------
                // Gather common (Student) fields
                // -----------------------------------
                String name = prompt(sc, "Name: ");
                String major = prompt(sc, "Major: ");
                String email = prompt(sc, "Email: ");
                String phone = prompt(sc, "Phone (or press Enter for default): ");

                // -----------------------------------
                // Gather Scholarship-specific fields
                // -----------------------------------
                String scholarshipName = prompt(sc, "Scholarship Name (e.g., Volvo Workers): ");
                double scholarshipAmount = promptDouble(sc, "Scholarship Amount (e.g., 15000): ");

                ScholarshipStudent ss;

                if (phone.isEmpty()) {
                    // constructor that chains to Student(name, major, email)
                    ss = new ScholarshipStudent(name, major, email, scholarshipAmount, scholarshipName);
                } else {
                    // full constructor including phone
                    ss = new ScholarshipStudent(name, major, email, phone, scholarshipAmount, scholarshipName);
                } // end if/else phone empty

                if (count < MAX) {
                    roster[count] = ss; // stored as Student reference (polymorphism)
                    count = count + 1;
                    System.out.println("Added ScholarshipStudent.\n");
                } else {
                    System.out.println("Roster is full. Cannot add more entries.\n");
                } // end if space left
            } // end else if scholarship





            else {
                System.out.println("Unrecognized option. Please type 'student', 'workstudy', or 'quit'.\n");
            } // end else (choice not recognized)
        } // end while main input loop

        // ------------------------------------------------------------
        // After loop: display all entries (polymorphic call happens).
        // If roster[i] is a WorkStudyStudent, its overridden display runs.
        // ------------------------------------------------------------
        System.out.println("\n=== Roster Summary (" + count + " entries) ===");

        int i = 0;
        while (i < count) {
            roster[i].displayStudent();
            i = i + 1;
        } // end while display

        System.out.println("Done. Goodbye!");
        sc.close(); // Always close your Scanner when finished.
    } // end main

    // ----------------------------------------------------------------------------
    // Helper method: prompt for a line of text and return the trimmed input.
    // Using one prompt method keeps code DRY and readable.
    // ----------------------------------------------------------------------------
    private static String prompt(Scanner sc, String message) {
        System.out.print(message);
        String line = sc.nextLine();
        return line.trim();
    } // end prompt

    // ----------------------------------------------------------------------------
    // Helper method: keep asking until we get a valid double.
    // If user presses Enter with no value, we return 0.0 (simple default).
    // ----------------------------------------------------------------------------
    private static double promptDouble(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String line = sc.nextLine();
            String trimmed = line.trim();

            if (trimmed.isEmpty()) {
                return 0.0; // default for demo
            } // end if empty

            try {
                double value = Double.parseDouble(trimmed);
                return value;
            } catch (NumberFormatException nfe) {
                System.out.println("Please enter a valid number (e.g., 12.50).");
            } // end try/catch
        } // end while
    } // end promptDouble
} // end class Main