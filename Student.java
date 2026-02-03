import java.util.Scanner;
import java.util.Arrays;

public class Student {
    private String id;
    private String name;
    private float score;
    private String rank;
    private static Student[] students = new Student[0];
    private static int count = 0;

    public Student(String id, String name, float score) {
        this.id = id;
        this.name = name;
        this.score = score;
        this.rank = this.getRankString();
    }

    private String getRankString() {
        if (score >= 8.0) {
            return "Gioi";
        } else if (score >= 6.5) {
            return "Kha";
        } else {
            return "Trung Binh";
        }
    }

    public static void addStudent() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap vao so sinh vien can them:");
        int studentsToAdd = 0;
        try {
            studentsToAdd = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Input khong hop le. Vui long nhap so nguyen.");
            return;
        }
        for (int i = 0; i < studentsToAdd; i++) {
            System.out.println("Nhap thong tin cho sinh vien thu " + (count + 1) + ":");
            System.out.print("Nhap ma SV: ");
            String id = sc.nextLine();
            System.out.print("Nhap ho ten: ");
            String name = sc.nextLine();
            System.out.print("Nhap diem: ");
            float score = Float.parseFloat(sc.nextLine());
            Student s = new Student(id, name, score);
            students = Arrays.copyOf(students, count + 1);
            students[count] = s;
            count++;
            System.out.println("Them sinh vien thanh cong.");
        }
    }

    public void displayStudent() {
        System.out.println(this.toString());
    }
    public static void displayAllStudents() {
        if (count == 0) {
            System.out.println("Danh sach rong");
            return;
        }
        System.out.printf("%-8s %-20s %-5s %-20s%n", "ID", "Name", "Score", "Rank");
        for (int i = 0; i < count; i++) {
            students[i].displayStudent();
        }
    }
    public void searchStudent() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap hoc luc can tim: ");
        String findRank = sc.nextLine();
        for (int i = 0; i < count; i++) {
        }
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public float getScore() { return score; }
    public String getRank() { return rank; }
    @Override
    public String toString() {
        return String.format("%-8s %-20s %-5.1f %-20s", id, name, score, rank);
    }
}
