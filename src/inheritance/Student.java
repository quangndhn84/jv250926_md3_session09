package inheritance;

import java.util.Scanner;

public class Student extends Person{
    //Thừa hưởng toàn bộ thuộc tính, constructor, phương thức của Person
    //Thuộc tính riêng
    private float marks;
    private String rank;

    public Student() {
    }

    public Student(String name, int age, String address, boolean sex, float marks, String rank) {
        super(name, age, address, sex);
        this.marks = marks;
        this.rank = rank;
    }

    public float getMarks() {
        return marks;
    }

    public void setMarks(float marks) {
        this.marks = marks;
    }

    public String getRank() {
        return rank;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }

    public void inputDataStudent(Scanner scanner) {
        //Nhập thông tin của Person
        super.inputDataPerson(scanner);
        //Nhập thông tin riêng của Person
        System.out.println("Nhập thông tin riêng của Person");
    }

    public void displayDataStudent() {
        //Hiển thị các thông tin của person
       super.displayPerson();
        System.out.println("Hiển thị thêm thông tin riêng của Student");
    }
}

