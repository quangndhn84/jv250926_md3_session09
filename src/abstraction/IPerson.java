package abstraction;

public interface IPerson {
    //Chỉ gồm các phương thức trừu tượng + hằng số (Trước Java 8)
    //Các phương thức mặc định là public abstract
    //Các thuộc tính mặc định là public static final (hằng số)
    public abstract void hello();
    void inputData();
    public static final float MARK_PASS = 5;
    float PI = 3.14F;
}
