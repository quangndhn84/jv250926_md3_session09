package static_final;

public class GuestManagement {
    public static void main(String[] args) {
        RikkeiEducation guest1 = new RikkeiEducation();
        //cntVisited khởi tạo với giá trị bằng 0, lưu trữ trong static Pool, sử dụng chung cho các đói tượng
        guest1.visited();
        System.out.println("Số lượt truy cập hiện tại: " + RikkeiEducation.cntVisited);//1
        RikkeiEducation guest2 = new RikkeiEducation();
        guest2.visited();
        System.out.println("Số lượt truy cập hiện tại: " + RikkeiEducation.cntVisited);//2
        RikkeiEducation guest3 = new RikkeiEducation();
        guest3.visited();
        System.out.println("Số lượt truy cập hiện tại: " + RikkeiEducation.cntVisited);//3
        System.out.println("Tổng 2 số 5 và 7 là: " + RikkeiEducation.addNumbers(5, 7));
    }
}
