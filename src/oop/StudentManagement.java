package oop;

import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {
        //1. Khởi tạo đối tượng sinh viên 1 mà không khởi tạo bất cứ thông tin gì của đối tượng
        //ClassName objectName = new Constructor(Arguments)
        Student student1 = new Student();
        //2. Khởi tạo đối tượng sinh viên 2 và khởi tạo mã sinh viên, tên sinh viên
        Student student2 = new Student("SV002", "Nguyễn Văn B");
        //3. Khởi tạo đối tượng sinh viên 3 và khởi tạo tất cả thông tin sinh viên
        Student student3 = new Student("SV003", "Nguyễn Văn C", 22, true, "HCM");
        //4. Khới tạo đối tượng sinh viên 4 và khởi tạo mã sinh viên, tên sinh viên, tuổi
        Student student4 = new Student("SV004", "Nguyễn Văn D", 25);
        //5. Nhập thông tin cho sinh viên 1
        Scanner scanner = new Scanner(System.in);
        System.out.println("********NHẬP THÔNG TIN SINH VIÊN 1************");
        student1.inputData(scanner);
        //6. Nhập các thông tin: tuổi, giới tính, địa chỉ cho sinh viên 2
        System.out.println("*********NHẬP THÔNG TIN SINH VIÊN 2************");
        //Sử dụng các phương thức setter gán giá trị các thuộc tính của đối tượng student2
        System.out.println("Nhập vào tuổi sinh viên 2:");
        student2.setAge(Integer.parseInt(scanner.nextLine()));
        System.out.println("Nhập vào giới tính cho sinh viên 2:");
        student2.setSex(Boolean.parseBoolean(scanner.nextLine()));
        System.out.println("Nhập vào địa chỉ sinh viên 2:");
        student2.setAddress(scanner.nextLine());
        //7. Tính tuổi trung bình của 4 sinh viên
        //Sử dụng phương thức getter lấy thông tin thuộc tính của đối tượng
        int avgAge = (student1.getAge() + student2.getAge() + student3.getAge() + student4.getAge()) / 4;
        System.out.println("Tuổi trung bình là: " + avgAge);
        //In thông tin các sinh viên
        System.out.println("********THÔNG TIN SINH VIEN 1***********");
        student1.displayData();
        System.out.println("********THÔNG TIN SINH VIEN 2***********");
        student2.displayData();
        System.out.println("********THÔNG TIN SINH VIEN 3***********");
        student3.displayData();
        System.out.println("********THÔNG TIN SINH VIEN 4***********");
        student4.displayData();
    }
}
