import java.io.*;
import java.util.*;

public class StudentManager {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static String FILE = "students.csv";

    public static void main(String[] args) {
        loadFromFile();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1 Add");
            System.out.println("2 View");
            System.out.println("3 Update");
            System.out.println("4 Delete");
            System.out.println("5 Exit");
            System.out.print("Choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> updateStudent();
                case 4 -> deleteStudent();
                case 5 -> {
                    saveToFile();
                    return;
                }
            }
        }
    }

    static void addStudent() {
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Maths: ");
        double maths = sc.nextDouble();
        System.out.print("English: ");
        double english = sc.nextDouble();

        students.add(new Student(id, name, maths,english));
        saveToFile();
    }

    static void viewStudents() {
        for (Student s : students) {
            System.out.println(s.id + " | " + s.name + " | " + s.maths+ " | " + s.english);
        }
    }

    static void updateStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        for (Student s : students) {
            if (s.id == id) {
                sc.nextLine();
                System.out.print("New Name: ");
                s.name = sc.nextLine();
                System.out.print("New Maths: ");
                s.maths = sc.nextDouble();
                System.out.print("New English: ");
                s.english = sc.nextDouble();
                saveToFile();
                return;
            }
        }
        System.out.println("Not found");
    }

    static void deleteStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        students.removeIf(s -> s.id == id);
        saveToFile();
    }

    static void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
            for (Student s : students) {
                pw.println(s.toCSV());
            }
        } catch (Exception e) {
            System.out.println("Save error");
        }
    }

    static void loadFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                students.add(new Student(
                        Integer.parseInt(p[0]),
                        p[1],
                        Double.parseDouble(p[2]),
                        Double.parseDouble(p[3])
                ));
            }
        } catch (Exception e) {
            System.out.println("No previous data");
        }
    }
}
