package abstraction;

public class Student extends Person {
    @Override
    public void hello() {
        System.out.println("Triển khai phương thức trừu tượng của lớp cha");
    }

    @Override
    public int addNumbers(int firstNumber, int secondNumber) {
        return firstNumber + secondNumber;
    }
}
