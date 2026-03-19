package ra.business;

import ra.entity.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentBusiness {
    List<Student> studentList =  new ArrayList<>();

    private static StudentBusiness instance;

    public void displayStudent(){
        if(studentList.isEmpty()){
            System.err.println("--- Danh sach sinh vien trong! ---");
        } else {
            System.out.println("--- Danh sach sinh vien ---");
            studentList.forEach(System.out::println);
            System.out.println("---------------------------");
        }
    }

    public void addStudent(){
        Optional<Student> addStudent;
    }

    public void updateStudent(){}

    public void searchStudentName(){}

    public void deleteStudent(){
        studentList.clear();
    }

    public void searchStudent(){}

    public void filterGPA(){}

}
