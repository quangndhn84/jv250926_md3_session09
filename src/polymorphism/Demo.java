package polymorphism;

public class Demo {
    public static void main(String[] args) {
        OverloadingDemo ovd = new OverloadingDemo();
        ovd.addNumbers(5, 7);
        ovd.addNumbers(5, 7, 9);
        SubClass child = new SubClass();
        child.talk("Nguyễn Duy Quang");
    }
}
