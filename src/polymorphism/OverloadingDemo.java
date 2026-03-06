package polymorphism;

public class OverloadingDemo {
    /*
     * NẠP CHỒNG: Điều kiện để nạp chồng
     * - Điều kiện cần: Các phương thức cùng tên trong cùng 1 lớp
     * - Điệu kiện đủ:
     *   + Khác số lượng tham số
     *   + Khác kiểu dữ liệu tham số
     *   + Khác thứ tự tham số
     * */
    public int addNumbers(int firstNumber, int secondNumber) {
        return firstNumber + secondNumber;
    }

    public int addNumbers(int firstNumber, int secondNumber, int thirdNumber) {
        return firstNumber + secondNumber + thirdNumber;
    }

    public float addNumbers(float firstNumber, float secondNumber) {
        return firstNumber + secondNumber;
    }

    public void test(int number, String name){
        System.out.println("In 1");
    }

    public void test(String name, int number){
        System.out.println("In 2");
    }
}
