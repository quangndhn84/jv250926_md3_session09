package abstraction;

public class StudentManagement {
    public static void main(String[] args) {
        //Khởi tạo đối tượng gián tiếp từ lớp trừu tượng, interface
        Person person = new Person() {
            @Override
            public void hello() {
                System.out.println("Triển khai phương thức trừu tượng của Person");
            }

            @Override
            public int addNumbers(int firstNumber, int secondNumber) {
                return firstNumber + secondNumber;
            }
        };
        IPerson person2 = new IPerson() {
            @Override
            public void hello() {
                System.out.println("Triển khai phương thức trừu tượng của IPerson");
            }

            @Override
            public void inputData() {
                System.out.println("Triển khai phương thức trừu tượng của IPerson");
            }
        };
    }
}
