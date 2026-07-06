import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Constants and Configuration
        final int MAX_STUDENTS = 10;

        // Parallel Arrays to store student information
        int[] studentIDs = new int[MAX_STUDENTS];
        String[] fullNames = new String[MAX_STUDENTS];
        int[] ages = new int[MAX_STUDENTS];
        String[] courses = new String[MAX_STUDENTS];
        double[] grades = new double[MAX_STUDENTS];
        boolean[] enrollmentStatuses = new boolean[MAX_STUDENTS];

        // Tracker for current number of students registered
        int studentCount = 0;
        int choice;

        System.out.println("=========================================");
        System.out.println("       STUDENT INFORMATION SYSTEM        ");
        System.out.println("=========================================");

        // Main Program Loop
        do {
            // Display Menu
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("[1] Add Student");
            System.out.println("[2] View All Students");
            System.out.println("[3] Search by ID");
            System.out.println("[4] View Statistics");
            System.out.println("[5] Exit");
            System.out.print("Enter your choice (1-5): ");

            // Validate menu selection input type
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number between 1 and 5.");
                System.out.print("Enter your choice (1-5): ");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline character

            // Handle user choices using a switch statement
            switch (choice) {
                case 1:
                    // Option 1: Add Student
                    if (studentCount >= MAX_STUDENTS) {
                        System.out.println("\n[Error] System full! Cannot add more than " + MAX_STUDENTS + " students.");
                        break;
                    }

                    System.out.println("\n--- Add New Student ---");

                    // Input and validate Student ID
                    System.out.print("Enter Student ID (Integer): ");
                    while (!scanner.hasNextInt()) {
                        System.out.println("Invalid ID. Must be an integer.");
                        System.out.print("Enter Student ID: ");
                        scanner.next();
                    }
                    int id = scanner.nextInt();
                    scanner.nextLine(); // Clear buffer

                    // Check for duplicate ID
                    boolean duplicate = false;
                    for (int i = 0; i < studentCount; i++) {
                        if (studentIDs[i] == id) {
                            duplicate = true;
                            break;
                        }
                    }
                    if (duplicate) {
                        System.out.println("[Error] A student with ID " + id + " already exists.");
                        break;
                    }

                    // Input Full Name
                    System.out.print("Enter Full Name: ");
                    String name = scanner.nextLine();

                    // Input and validate Age
                    int age = -1;
                    while (age <= 0) {
                        System.out.print("Enter Age (Positive integer): ");
                        if (scanner.hasNextInt()) {
                            age = scanner.nextInt();
                            if (age <= 0) {
                                System.out.println("Age must be greater than 0.");
                            }
                        } else {
                            System.out.println("Invalid input. Please enter a valid number.");
                            scanner.next(); // Clear invalid token
                        }
                    }
                    scanner.nextLine(); // Clear buffer

                    // Input Course
                    System.out.print("Enter Course: ");
                    String course = scanner.nextLine();

                    // Input and validate Grade
                    double grade = -1;
                    while (grade < 0 || grade > 100) {
                        System.out.print("Enter Grade / Score (0.0 - 100.0): ");
                        if (scanner.hasNextDouble()) {
                            grade = scanner.nextDouble();
                            if (grade < 0 || grade > 100) {
                                System.out.println("Grade must be between 0 and 100.");
                            }
                        } else {
                            System.out.println("Invalid input. Please enter a valid decimal number.");
                            scanner.next(); // Clear invalid token
                        }
                    }
                    scanner.nextLine(); // Clear buffer

                    // Input Enrollment Status
                    System.out.print("Is the student currently enrolled? (true/false): ");
                    while (!scanner.hasNextBoolean()) {
                        System.out.println("Invalid input. Please type 'true' or 'false'.");
                        System.out.print("Is the student currently enrolled? (true/false): ");
                        scanner.next();
                    }
                    boolean enrolled = scanner.nextBoolean();
                    scanner.nextLine(); // Clear buffer

                    // Save data into the parallel arrays
                    studentIDs[studentCount] = id;
                    fullNames[studentCount] = name;
                    ages[studentCount] = age;
                    courses[studentCount] = course;
                    grades[studentCount] = grade;
                    enrollmentStatuses[studentCount] = enrolled;

                    studentCount++;
                    System.out.println("Student record added successfully!");
                    break;

                case 2:
                    // Option 2: View All Students
                    if (studentCount == 0) {
                        System.out.println("\nNo student records available.");
                        break;
                    }

                    System.out.println("\n-------------------------------------------------------------------------------------------------");
                    System.out.printf("%-10s %-20s %-5s %-15s %-8s %-10s %-15s\n",
                            "ID", "Name", "Age", "Course", "Grade", "Enrolled", "Standing");
                    System.out.println("-------------------------------------------------------------------------------------------------");

                    // Loop through records and format output
                    for (int i = 0; i < studentCount; i++) {
                        String standing;
                        if (grades[i] >= 90) {
                            standing = "Dean's Lister";
                        } else if (grades[i] >= 75) {
                            standing = "Passed";
                        } else {
                            standing = "Failed";
                        }

                        System.out.printf("%-10d %-20s %-5d %-15s %-8.2f %-10b %-15s\n",
                                studentIDs[i], fullNames[i], ages[i], courses[i], grades[i], enrollmentStatuses[i], standing);
                    }
                    System.out.println("-------------------------------------------------------------------------------------------------");
                    break;

                case 3:
                    // Option 3: Search by ID
                    if (studentCount == 0) {
                        System.out.println("\nNo student records available to search.");
                        break;
                    }

                    System.out.print("\nEnter Student ID to search: ");
                    while (!scanner.hasNextInt()) {
                        System.out.println("Invalid ID format.");
                        System.out.print("Enter Student ID to search: ");
                        scanner.next();
                    }
                    int searchId = scanner.nextInt();
                    scanner.nextLine(); // Clear buffer

                    boolean found = false;
                    for (int i = 0; i < studentCount; i++) {
                        // Using relational operator (==) to find match
                        if (studentIDs[i] == searchId) {
                            System.out.println("\n--- Record Found ---");
                            System.out.println("ID: " + studentIDs[i]);
                            System.out.println("Name: " + fullNames[i]);
                            System.out.println("Age: " + ages[i]);
                            System.out.println("Course: " + courses[i]);
                            System.out.println("Grade: " + grades[i]);
                            System.out.println("Enrolled: " + enrollmentStatuses[i]);
                            found = true;
                            break; // Stop looking once found
                        }
                    }

                    if (!found) {
                        System.out.println("Student with ID " + searchId + " not found.");
                    }
                    break;

                case 4:
                    // Option 4: View Statistics
                    if (studentCount == 0) {
                        System.out.println("\nNo records available to compute statistics.");
                        break;
                    }

                    double totalGradesSum = 0;
                    double topGrade = grades[0];
                    String topStudentName = fullNames[0];

                    // Loop to compute totals and evaluate top student
                    for (int i = 0; i < studentCount; i++) {
                        totalGradesSum += grades[i];

                        // Comparison operator to track highest scoring student
                        if (grades[i] > topGrade) {
                            topGrade = grades[i];
                            topStudentName = fullNames[i];
                        }
                    }

                    double averageGrade = totalGradesSum / studentCount;

                    System.out.println("\n--- Class Statistics ---");
                    System.out.println("Total Number of Students: " + studentCount);
                    System.out.printf("Average Grade of the Class: %.2f\n", averageGrade);
                    System.out.printf("Top Student: %s (Grade: %.2f)\n", topStudentName, topGrade);
                    break;

                case 5:
                    // Option 5: Exit
                    System.out.println("\nExiting Student Information System. Thank you!");
                    break;

                default:
                    System.out.println("Invalid selection. Please choose an option from 1 to 5.");
            }

        } while (choice != 5);

        scanner.close();
    }
}