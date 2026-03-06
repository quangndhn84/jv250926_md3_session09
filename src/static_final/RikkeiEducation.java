package static_final;

public class RikkeiEducation {
    //Đếm số lượng truy cập vào website Rikkei Education
    //Được khởi tạo 1 lần khi lớp được nạp vào bộ nhớ , lưu trong static pool của heap
    //Thuộc về lớp, sử dụng chung cho tất cả các đối tượng được khởi tạo từ lớp RikkeiEducation
    public static int cntVisited = 0;

//    public int getCntVisited() {
//        return cntVisited;
//    }
//
//    public void setCntVisited(int cntVisited) {
//        this.cntVisited = cntVisited;
//    }

    public void visited() {
        cntVisited++;
    }

    public static int addNumbers(int firstNumber, int secondNumber) {
        return firstNumber + secondNumber;
    }
}
