
public class Main {
    private static QuanLyBanHang qlx = new QuanLyBanHang();
    private static QuanLyNguoi qln = new QuanLyNguoi();
    private static String fileNameOTO ="OTO.txt";
    private static String fileNameNguoi ="Nguoi.txt";
    public static void main(String[] args) {
        qlx.ReadData(fileNameOTO);
        qln.ReadData(fileNameNguoi);
        while (true) {
            Input.clearScreen();
            System.out.println("=============Menu==================");
            System.out.println("1. Quan ly xe(Nhan vien thuc hien).");
            System.out.println("2. Quan ly nguoi(Nhan vien/ Khach hang).");
            System.out.println("3.Mua xe");
            System.out.println("0.Thoat chuong trinh");  
            int lc = Input.gioiHanNhap("Moi ban chon: ", 0, 3);
            Input.clearScreen();

            switch (lc) {
                case 1:
                    menuQuanLyXe();
                    break;
                case 2:
                    menuQuanLyNguoi();
                    break;
                case 3:
                    menuMuaXe();
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh.");
                    qlx.WriteData(fileNameOTO);
                    qln.WriteData(fileNameNguoi);
                    System.exit(0);
                    break;
            }
        }

    }
    public static void menuQuanLyXe(){
        while (true) {
            Input.clearScreen();
            System.out.println("========Menu-QuanLyXe========");
            System.out.println("1.Them xe(Sieu xe/Xe pho thong).");
            System.out.println("2.Tim kiem xe.");
            System.out.println("3. Xoa xe.");
            System.out.println("4.Cap nhat xe.");
            System.out.println("5. Hien thi thong tin xe.");
            System.out.println("0. Tro lai menu chinh.");
            int lcx = Input.gioiHanNhap("Moi ban chon: ", 0, 5);
             Input.clearScreen();
            switch (lcx) {
                case 1:
                    qlx.them();
                    System.out.println("Them xe thanh cong.");
                    Input.sc.nextLine();
                    break;
                case 2:
                    System.out.print("Nhap vao ma xe can tim: ");
                    String ma = Input.sc.nextLine();
                    qlx.timKiem(ma);
                    Input.sc.nextLine();
                    break;
                case 3:
                    qlx.xoa();
                    Input.sc.nextLine();
                    break;
                case 4:
                    qlx.capNhat();
                    System.out.println("Cap nhat thanh cong.");
                    Input.sc.nextLine();
                    break;
                case 5:
                    qlx.hienThiThongTin();
                    Input.sc.nextLine();
                    break;
                case 0:
                    return;
            }

            
        }
    }
    public static void menuQuanLyNguoi(){
        while (true) {
            Input.clearScreen();
            System.out.println("==========Menu-QuanLyNguoi=========");
            System.out.println("1.Them(Nhan vien/Khach hang).");
            System.out.println("2.Tim kiem.");
            System.out.println("3.Xoa.");
            System.out.println("4.Cap nhat.");
            System.out.println("5.Hien thi thong tin.");
            System.out.println("0.Tro ve menu chinh.");
            int lcn = Input.gioiHanNhap("Moi ban nhap: ", 0, 5); 
            Input.clearScreen();
            switch (lcn) {
                 case 1:
                    qln.them();
                    Input.sc.nextLine();
                    
                    break;
                case 2:
                    System.out.println("Nhap vao ma can tim kiem");
                    String ma = Input.sc.nextLine();
                    qln.timKiem(ma);
                    Input.sc.nextLine();
                    break;
                case 3:
                    qln.xoa();
                    Input.sc.nextLine();
                    break;
                case 4:
                    qln.capNhat();
                    System.out.println("Cap nhat thanh cong.");
                    Input.sc.nextLine();
                    break;
                case 5:
                    qln.hienThiThongTin();
                    Input.sc.nextLine();
                    break;
                case 0:
                    return;
            }

        }
    }
    public static void menuMuaXe(){
        KhachHang kh = new KhachHang();
        while (true) {
            Input.clearScreen();
            System.out.println("==========Menu-MuaXe===============");
            System.out.println("1.Xem danh sach xe theo muc(Sieu xe/Xe pho thong).");
            System.out.println("2.Chon xe de mua.");
            System.out.println("3.Thanh toan.");
            System.out.println("4.Xem hoa don mua hang.");
            System.out.println("0.Tro ve menu chinh.");
            int lcm = Input.gioiHanNhap("Moi ban nhap: ", 0, 4);
            Input.clearScreen();
            switch (lcm) {
                 case 1:
                    qlx.hienThiThongTin();
                    Input.sc.nextLine();
                    break;
                case 2:
                    kh = null;
                    while (true) {
                        System.out.print("Nhap ma khach hang: ");
                        String makh = Input.sc.nextLine().trim();

                        kh = qln.timKhachHangTheoMa(makh);

                        if (kh != null) break;

                        System.out.println("khong tim thay khach hang voi ma: " + makh);
                        System.out.println("Vui long nhap lai.\n");
                    }

                    OTO otoDaMua = null;
                    while (true) {
                        System.out.print("Nhap xe muon mua: ");
                        String ma = Input.sc.nextLine().trim();

                        otoDaMua = qlx.layXeTheoMa(ma);

                        if (otoDaMua != null) break;

                        System.out.println("Khong tim thay xe voi ma: " + ma);
                        System.out.println("Vui long chon lai.\n");
                    }

                    if (otoDaMua != null) {
                        kh.muaXe(otoDaMua);
                    System.out.println("Chon xe thanh cong, vui long thanh toan!");
                    } 
                    Input.sc.nextLine();
                    break;
                case 3:
                    kh.thanhToan();
                    Input.sc.nextLine();
                    break;
                case 4:
                    kh.xemHoaDon();
                    Input.sc.nextLine();
                    break;
                case 0:
                    return;
            }
            
        }
    }
}