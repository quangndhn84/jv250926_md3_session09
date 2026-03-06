package oop;

import java.util.Scanner;

public class Student {
    /*
     * Xây dựng lớp sinh viên gồm các thành phần sau:
     * 1. Các thuộc tính gồm:
     *   - Mã sinh viên, Tên sinh viên, tuổi, giới tính, địa chỉ
     * 2. Các hàm tạo:
     *   - Hàm tạo 0 tham số
     *   - Hàm tạo để khởi tạo mã sinh viên và tên sinh viên
     *   - Hàm tạo để khởi tạo tất cả thông tin sinh viên
     * 3. Các phương thức
     *   - Phương thức getter/setter cho tất cả các thuộc tính
     *   - Phương thức tính tổng 2 số nguyên
     *   - Phương thức nhập thông tin cho sinh viên
     *   - Phương thức in thông tin các sinh viên
     *
     * */
    //1. Fields | Properties | Attributes: Mô tả đặc điểm (bên ngoài) của đối tượng
    //Syntax: Access Modifier (private) + Datatype + atrName
    //Tính bao đóng: các thuộc tính phải khai báo là private, muốn truy cập thì phải qua các phương thức getter/setter
    private String studentId;
    private String studentName;
    private int age;
    private boolean sex;
    private String address;

    //2. Constructors: Hàm tạo giúp khởi tạo các đối tượng từ lớp
    //Default Constructor: hàm tạo không tham số (Mặc định)
    public Student() {
    }

    //Constructor 2 tham số: mã sinh viên và tên sinh viên
    public Student(String studentId, String studentName) {
        //this: chỉ ra đối tượng đang làm việc
        this.studentId = studentId;
        this.studentName = studentName;
    }

    //Constructor đầy đủ tham số: khởi tạo tất cả thông tin đối tượng sinh viên
    public Student(String studentId, String studentName, int age, boolean sex, String address) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
        this.sex = sex;
        this.address = address;
    }

    public Student(String studentId, String studentName, int age) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
    }

    //3. Methods: Các phương thức thể hiện hành vi của đối tượng
    //Syntax: Access Modifier + ReturnData + methodName(params)
    //3.1. Getter/Setter: public API giúp truy cập gián tiếp vào các thuộc tính của đối tượng
    //Getter/Setter: cài đặt quyền để có thể truy cập vào thuộc tính
    //Getter: Lấy thông tin thuộc tính của đối tượng
    public String getStudentId() {
        return studentId;
    }

    //Setter: Gán giá trị cho các thuộc tính của đối tượng
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean isSex() {
        return sex;
    }

    public void setSex(boolean sex) {
        this.sex = sex;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    //3.2. Methods Behavior: các phương thức thể hiện hành vi
    public int addNumbers(int firstNumber, int secondNumber) {
        return firstNumber + secondNumber;
    }

    public void inputData(Scanner scanner) {
        System.out.println("Nhập vào mã sinh viên:");
        this.studentId = scanner.nextLine();
        System.out.println("Nhập vào tên sinh viên:");
        this.studentName = scanner.nextLine();
        System.out.println("Nhập vào tuổi sinh viên:");
        this.age = Integer.parseInt(scanner.nextLine());
        System.out.println("Nhập vào giới tính sinh viên:");
        this.sex = Boolean.parseBoolean(scanner.nextLine());
        System.out.println("Nhập vào địa chỉ sinh viên:");
        this.address = scanner.nextLine();
    }

    public void displayData() {
        System.out.printf("Mã SV: %s - Tên SV: %s - Tuổi: %d - Giới tính: %s - Địa chỉ: %s\n",
                this.studentId, this.studentName, this.age, this.sex ? "Nam" : "Nữ", this.address);
    }
}
