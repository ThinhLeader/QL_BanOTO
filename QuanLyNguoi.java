import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

public class QuanLyNguoi implements IQuanLy, IReadWrite {
    ArrayList<KhachHang>danhSachKH = new ArrayList<>();
    ArrayList<NhanVien>danhSachNV = new ArrayList<>();
    //them nhan vien
    public void them(){
        System.out.println("1.Them nhan vien. ");
        System.out.println("2.Them khach hang.");
        int chon = Input.gioiHanNhap("Moi ban nhap: ", 1, 2);
        if (chon ==1) {
            NhanVien nv = new NhanVien();
                nv.nhap();
                for(NhanVien n : danhSachNV){
                    if(n.getMaNV().equalsIgnoreCase(nv.getMaNV())){
                        System.out.println("Ma nhan vien da ton tai, nhap lai!");
                        Input.sc.nextLine();
                        return; 
                    }
                }
                danhSachNV.add(nv);
                System.out.println("Them thanh cong");
        }
        else if (chon == 2) {
            KhachHang kh = new KhachHang();
            kh.nhap();
            for(KhachHang k : danhSachKH){
                if (k.getMaKH().equalsIgnoreCase(kh.getMaKH())) {
                    System.out.println("Ma khach hang da ton tai, nhap lai!!");
                    Input.sc.nextLine();
                    return;
                }
            }
            danhSachKH.add(kh);
            System.out.println("Them thanh cong");
        }
    }
    //tim kiem
    public void timKiem(String id){
        for(NhanVien nv :danhSachNV){
            if (nv.getMaNV().equalsIgnoreCase(id)) {
                nv.xuat();
                return;
            }
        }
        for(KhachHang kh :danhSachKH){
            if (kh.getMaKH().equalsIgnoreCase(id)) {
                kh.xuat();
                return;   
            }
        }
        System.out.println("Khong tim thay.");
    }
    //xoa
    public void xoa() {
        System.out.print("Nhap ma muon xoa: ");
        String ma = Input.sc.nextLine();

        boolean daXoa = danhSachKH.removeIf(kh -> kh.getMaKH().equalsIgnoreCase(ma));
        daXoa |= danhSachNV.removeIf(nv -> nv.getMaNV().equalsIgnoreCase(ma));

        if(daXoa) {
            System.out.println("Xoa nguoi co ma: " + ma + " thanh cong!");
        } else {
            System.out.println("Khong tim thay nguoi co ma: " + ma + ".");
        }
    }
    //capnhat
    public void capNhat(){
        System.out.print("Nhap ma muon cap nhat: ");
        String ma = Input.sc.nextLine();
        for (NhanVien nv : danhSachNV) {
            if (nv.getMaNV().equalsIgnoreCase(ma)) {
                nv.nhap();        
            }
        }

        for (KhachHang kh : danhSachKH) {
            if (kh.getMaKH().equalsIgnoreCase(ma)) {
                kh.nhap();
                return;
            }
        }
        System.out.println("Khong tim thay ma can cap nhat");
    }
    //hienthi
    public void hienThiThongTin() {
    System.out.println("Ban muon hien thi danh sach nao?");
    System.out.println("1. Nhan vien");
    System.out.println("2. Khach hang");
    int chon = Input.gioiHanNhap("Moi ban nhap: ", 1, 2);

    if (chon == 1) {
        if (danhSachNV.isEmpty()) {
            System.out.println("Danh sach nhan vien trong!");
            return;
        }
        System.out.println("===================================DANH SACH NHAN VIEN==============================================================");
        System.out.printf("%-10s %-20s %-20s %-35s %-10s %-10s %-10s\n", 
            "MaNV", "HoTen", "SDT", "DiaChi", "Luong","ChucVu","ThucLanh");
        System.out.println("--------------------------------------------------------------------------------------------------------------------");
        for(NhanVien nv: danhSachNV)
            nv.hienThiBang();
    } else if (chon == 2) {
        if (danhSachKH.isEmpty()) {
            System.out.println("Danh sach khach hang trong!");
            return;
        }
        System.out.println("===================================DANH SACH KHACH HANG========================");
        System.out.printf("%-10s %-20s %-20s %-15s\n",
            "MaKH", "HoTen", "SDT", "DiaChi");
        System.out.println("-------------------------------------------------------------------------------");
        for(KhachHang kh: danhSachKH)
            kh.hienThiBang();
    }
    // dung de mua xe
    }
    public KhachHang timKhachHangTheoMa(String maKH) {
        for (KhachHang kh : danhSachKH) {
          if (kh.getMaKH().equalsIgnoreCase(maKH)) {
             return kh;
          }
        }
        return null;
    }
    // Ghi file
    @Override
    public void WriteData(String path) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            for (KhachHang kh : danhSachKH) {
                bw.write(kh.toDataString());
                bw.newLine();
            }
            for (NhanVien nv : danhSachNV) {
                bw.write(nv.toDataString());
                bw.newLine();
            }
            System.out.println("Ghi file thanh cong!");
        } catch (Exception e) {
            System.out.println("loi ghi file: " + e.getMessage());
            }
    }
    //Doc file
    @Override
    public void ReadData(String path) {
        danhSachKH.clear();
        danhSachNV.clear();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith("KH")) {
                    KhachHang kh = KhachHang.parse(line);
                    if (kh != null) danhSachKH.add(kh);
                } else if (line.startsWith("NV")) {
                    NhanVien nv = NhanVien.parse(line);
                    if (nv != null) danhSachNV.add(nv);
                }
            }
            System.out.println("doc file thanh cong!");
        } catch (Exception e) {
            System.out.println("loi doc file: " + e.getMessage());
        }
    }
}  



    

