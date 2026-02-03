import java.util.Scanner;

public class HN_K24_CNTT1_NguyenThacHung {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("=== QUAN LY DIEM SINH VIEN ===");
            System.out.println("1. Nhap danh sach sinh vien");
            System.out.println("2. Hien thi danh sach sinh vien");
            System.out.println("3. Tim kiem sinh vien theo hoc luc");
            System.out.println("4. Sap xep theo hoc luc giam dan");
            System.out.println("5. Thoat");
            int menu = 0;
            menu = Integer.parseInt(sc.nextLine());
            switch (menu) {
                case 1:
                    Student.addStudent();
                    break;
                case 2:
                    Student.displayAllStudents();
                    break;
                case 3:

                    break;
                case 4:

                    break;
                case 5:
                    System.out.println("Thoat");
                    return;
                default:
                    System.out.println("Lua chon khong hop le");
            }
        }
    }
}
