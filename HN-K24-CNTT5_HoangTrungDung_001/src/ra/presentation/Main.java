package ra.presentation;

import ra.business.StudentBusiness;
import ra.entity.Student;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentBusiness student = new StudentBusiness();
        int choice;
        do {
            System.out.println("""
                    -------------- QUAN LY DANH SACH SINH VIEN --------------
                    1. Hien thi danh sach toan bo sinh vien
                    2. Them moi sinh vien
                    3. Cap nhat thong tin theo ma sinh vien
                    4. Xoa sinh vien theo ma sinh vien
                    5. Tim kiem sinh vien theo ten
                    6. Loc danh sach sinh vien gioi
                    7. Sap xep danh sach sinh vien giam dan theo diem
                    8. Thoat
                    ---------------------------------------------------------
                    Lua chon cua ban:
                    """);
            choice = scanner.nextInt();
            try {
                switch (choice) {
                    case 1:
                        student.displayStudent();
                        break;
                    case 2:
                        System.out.println("Nhap Id sinh vien: ");
                        String studentId = scanner.next();
                        System.out.println("Nhap ten sinh vien: ");
                        String studentName = scanner.next();
                        System.out.println("Nhap tuoi: ");
                        int age = scanner.nextInt();
                        System.out.println("Nhap GPA: ");
                        double gpa = scanner.nextDouble();
                        System.out.println("--- Them sinh vien thanh cong! ---");
                        student.addStudent();
                        break;
                    case 3:
                        System.out.println("Nhap Id sinh vien can cap nhat: ");
                        String updateStudentID = scanner.next();
                        System.out.println("Nhap ten sinh vien can cap nhat: ");
                        String updateStudentName = scanner.next();
                        System.out.println("Nhap tuoi sinh vien can cap nhat: ");
                        int updateAge = scanner.nextInt();
                        System.out.println("Nhap GPA can cap nhat: ");
                        double updateGPA = scanner.nextDouble();
                        System.out.println("--- Cap nhat sinh vien thanh cong! ---");
                        student.updateStudent();
                        break;
                    case 4:
                        student.deleteStudent();
                        System.out.println("--- Da xoa danh sach sinh vien thanh cong! ---");
                        break;
                    case 5: break;
                    case 6: break;
                    case 7: break;
                    case 8:
                        System.out.println("--- Da thoat chuong trinh thanh cong! ---");
                        break;
                    default:
                        System.err.println("--- Lua chon khong hop le! ---");
                        break;
                }
            } catch (Exception e) {
                System.out.println("Loi: " + e.getMessage());
            }
        } while (choice != 8);
    }
}
