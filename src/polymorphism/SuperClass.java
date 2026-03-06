package polymorphism;

public class SuperClass {
    /*
     * GHI ĐÈ: Điều kiện để ghi đè
     * - Điều kiện cần: Có quan hệ kế thừa
     * - Điều kiện đủ:
     *   + Cùng kiểu dữ liệu trả về, tên phương thức, các tham số
     *   + Bổ từ truy cập phương thức ghi đè phải lớn hơn hoặc bằng phương thức bị ghi đè
     * */

    public void talk(String name) {
        System.out.println("Nói giọng miền bắc: xin chào " + name);
    }
}
