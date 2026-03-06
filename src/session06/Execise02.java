package session06;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Execise02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String fullName = "", email = "", phone = "", password = "";
        do {
            System.out.println("***********QUẢN LÝ NGƯỜI DÙNG*****************");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hóa họ và tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn:");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("Nhập vào họ và tên:");
                    fullName = scanner.nextLine();
                    System.out.println("NHập vào email:");
                    email = scanner.nextLine();
                    System.out.println("Nhập vào số điện thoại:");
                    phone = scanner.nextLine();
                    System.out.println("Nhập vào mật khẩu:");
                    password = scanner.nextLine();
                    break;
                case 2:
                    /*
                     * Chuẩn hóa họ và tên:
                     * - Các từ cách nhau 1 space, không có khoảng trắng ở đầu và cuối
                     * - Bắt đầu các từ là 1 ký tự viết hoa, các ký tự sau viết thường
                     * VD:         nGuyeN    dUy    qUAng    --> Nguyen Duy Quang
                     * */
                    //1. Loại bỏ các khoảng trắng ở đầu và cuối, mỗi từ cách nhau 1 dấu space
                    String nameTrim = fullName.trim().replaceAll("\\s+", " ");
                    //2. Bắt đầu các từ là 1 ký tự viết hoa, các ký tự sau viết thường
                    //-- 2.1. Cắt các từ thành các phần từ của 1 mảng String
                    //nGuyeN dUy qUAng --> {nGuyenN, dUy, qUAng}
                    String[] arrNames = nameTrim.split(" ");
                    //-- 2.2. Duyệt các từ, và chuẩn hóa các từ --> chuỗi chuẩn hóa
                    StringBuilder nameStandand = new StringBuilder();
                    for (String element : arrNames) {
                        nameStandand.append(Character.toUpperCase(element.charAt(0)))
                                .append(element.substring(1).toLowerCase())
                                .append(" ");
                    }
                    //Nguyen Duy Quang
                    String fullNameStandard = nameStandand.toString().trim();
                    System.out.println("Chuỗi sau khi chuẩn hóa là: " + fullNameStandard);
                    break;
                case 3:
                    //Kiểm tra email hợp lệ: có @ và .
                    //VD: quangnd@rikkeisoft.com
                    String emailRegex = "[A-Za-z0-9]{3,}@[A-Za-z]{3,}.[a-z]{2,3}";
                    if (Pattern.matches(emailRegex, email)) {
                        System.out.println("Email hợp lệ");
                    } else {
                        System.err.println("Email không hợp lệ");
                    }
                    break;
                case 4:
                    //Số điện thoại hợp lệ: gồm 10 số, bắt đầu 090, 091, 098, 035
                    String phoneRegex = "(090|091|098|035)\\d{7}";
                    if (Pattern.matches(phoneRegex, phone)) {
                        System.out.println("Số điện thoại hợp lệ");
                    } else {
                        System.err.println("Số điện thoại không hợp lệ");
                    }
                    break;
                case 5:
                    /*
                    * Mật khẩu mạnh:
                    * - Tối thiểu 8 ký tự
                    * - Gồm các ký tự anphabet thường - hoa, ký tự số, ký tự đặc biệt
                    * */
                    String passwordRegex = "(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[!@#$%^&*()])[a-zA-Z0-9!@#$%^&*()]{8,}";
                    if (Pattern.matches(passwordRegex, password)) {
                        System.out.println("Mật khẩu hợp lệ");
                    }else{
                        System.err.println("Mật khẩu không hợp lệ");
                    }
                    break;
                case 6:
                    System.exit(0);
                default:
                    System.err.println("Vui lòng nhập từ 1-6");
            }
        } while (true);
    }
}
