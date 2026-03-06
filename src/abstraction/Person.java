package abstraction;

public abstract class Person {
    //Trong lớp trừu tượng, interface mới có phương thức trừu tượng
    //Phương thức trừu tượng: không có thân, không có phần triển khai (abstract)
    public abstract void hello();

    public abstract int addNumbers(int firstNumber, int secondNumber);

    //Chứa các phương thức thực thi
    public void printNumbers(int number) {
        System.out.println("Giá trị số nguyên là: " + number);
    }
}
