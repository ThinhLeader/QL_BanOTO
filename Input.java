import java.time.LocalDate;
import java.util.Scanner;

public class Input {
    public static final Scanner sc=new Scanner(System.in);

    //Hàm xóa màn hình
    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    //Hàm giới hạn khoảng nhập
    public static int gioiHanNhap(String msg, int a, int b){
        while (true) {
            try {
                System.out.print(msg);
                int so=Integer.parseInt(sc.nextLine());

                if (so<a || so>b)
                    System.out.println("Gia tri nhap vao nam trong khoang "+a+"-"+b+"!");
                else 
                    return so;
            } catch (Exception e) {
                System.out.println("Gia tri nhap vao phai la so nguyen");
            }
        }
    }
    //ham nhap ngay
    public static int nhapNam(String msg) {
        int namHienTai = LocalDate.now().getYear();
        int nam;

        while (true) {
            try {
                System.out.print(msg);
                nam = Integer.parseInt(sc.nextLine());

                if (nam <= namHienTai) {
                    return nam;   // hợp lệ
                } else {
                    System.out.println("Nam nhap vao khong duoc lon hon nam hien tai (" + namHienTai + ")!");
                }

            } catch (Exception e) {
                System.out.println("Gia tri nhap vao phai la so nguyen!");
            }
        }
    }
    //Nhap so
    public static String nhapSDT() {
        while (true) {
            System.out.print("Nhap so dien thoai: ");
            String sdt = sc.nextLine().trim();

            if (!sdt.matches("\\d+")) {
                System.out.println("So dien thoai chi duoc chua so! Moi nhap lai.");
                continue;
            }

            return sdt;
        }
    }


    
}
