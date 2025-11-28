import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

public class QuanLyBanHang implements IQuanLy, IReadWrite{
    ArrayList<SieuXe>danhSachSieuXe = new ArrayList<>();
    ArrayList<XePhoThong>danhSachXePT = new ArrayList<>();
    //them

    public void them(){
        System.out.println("1.Them sieu xe.");
        System.out.println("2.Them xe pho thong.");
        int chon = Input.gioiHanNhap("Moi ban nhap: ", 1, 2);
        if (chon==1) {
            SieuXe s = new SieuXe();
            s.nhap();
            danhSachSieuXe.add(s);
        }
        else if (chon == 2) {
            XePhoThong pt = new XePhoThong();
            pt.nhap();
            danhSachXePT.add(pt);
        }
    }
    //timkiem
    public void timKiem(String id){
        for(SieuXe s :danhSachSieuXe){
            if (s.getMaXe().equalsIgnoreCase(id)) {
                s.xuat();
                return;
            }
        }   
        for(XePhoThong pt : danhSachXePT){
            if (pt.getMaXe().equalsIgnoreCase(id)) {
                pt.xuat();
                return;
            }   
        }
        System.out.println("Khong tim thay xe.");    
    }
    //xoa
    public void xoa() {
        System.out.print("Nhap ma muon xoa: ");
        String ma = Input.sc.nextLine();

        boolean daXoa = danhSachSieuXe.removeIf(s -> s.getMaXe().equalsIgnoreCase(ma));
        daXoa |= danhSachXePT.removeIf(pt -> pt.getMaXe().equalsIgnoreCase(ma));

        if(daXoa) {
            System.out.println("Xoa xe co ma: " + ma + " thanh cong!");
        } else {
            System.out.println("Khong tim thay xe co ma: " + ma + ".");
        }
    }

    //capnhat
    public void capNhat(){
        System.out.print("Nhap ma muon cap nhat: ");
        String ma = Input.sc.nextLine();
        for(SieuXe s : danhSachSieuXe){
            if (s.getMaXe().equalsIgnoreCase(ma)) {
                s.nhap();
            }
        }
        for(XePhoThong pt : danhSachXePT){
            if (pt.getMaXe().equalsIgnoreCase(ma)) {
                pt.nhap();
            }
        }
        System.out.println("Khong tim thay ma can cap nhat.");
    }
    //hien thi thong tin
    public void hienThiThongTin(){
        System.out.println("Ban muon hien thi danh sach nao?");
        System.out.println("1. Sieu xe");
        System.out.println("2. Xe pho thong");
        int chon = Input.gioiHanNhap("Moi ban nhap: ", 1, 2);

        if (chon == 1) {
            if (danhSachSieuXe.isEmpty()) {
                System.out.println("Danh sach sieu xe trong!");
                return;
            }
            System.out.println("===================================DANH SACH SIEU XE==================================================");
            System.out.printf("%-10s %-15s %-10s %-10s %-15s %-15s %-15s %-10s\n", 
                "MaXe", "TenXe", "GiaGoc", "Hang", "NamSanXuat","TocDoToiDa","MaLuc","GiaBan");
            System.out.println("---------------------------------------------------------------------------------------------------------");
            for(SieuXe s: danhSachSieuXe)
                s.hienThiBang();
        } else if (chon == 2) {
            if (danhSachXePT.isEmpty()) {
                System.out.println("Danh sach xe pho thong trong!");
                return;
            }
            System.out.println("===================================DANH SACH XE PHO THONG==================================");
            System.out.printf("%-10s %-15s %-10s %-10s %-15s %-15s %-15s %-10s\n",
                "MaXe", "TenXe", "GiaGoc", "Hang","NamSanXuat","LoaiHopSo","TieuHaoNhienLieu","GiaBan");
            System.out.println("--------------------------------------------------------------------------");
            for(XePhoThong pt: danhSachXePT)
                pt.hienThiBang();
        }
    }
    public OTO layXeTheoMa(String id) {
        for (SieuXe sx : danhSachSieuXe) {
            if (sx.getMaXe().equalsIgnoreCase(id)) return sx;
        }
        for (XePhoThong pt : danhSachXePT) {
            if (pt.getMaXe().equalsIgnoreCase(id)) return pt;
        }
        return null;
    }
    @Override
    public void WriteData(String path) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            for (SieuXe s : danhSachSieuXe) {
                bw.write(s.toDataString());
                bw.newLine();
            }
            for (XePhoThong pt : danhSachXePT) {
                bw.write(pt.toDataString());
                bw.newLine();
            }
            System.out.println("Ghi file thanh cong!");
        } catch (Exception e) {
            System.out.println("Loi ghi file: " + e.getMessage());
            }
    }
    @Override
    public void ReadData(String path) {
        danhSachSieuXe.clear();
        danhSachXePT.clear();
        
        ArrayList<SieuXe> temp1 = new ArrayList<>();
        ArrayList<XePhoThong> temp2 = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith("SX")) {
                    SieuXe s = SieuXe.parse(line);
                    if (s != null) temp1.add(s);
                } else if (line.startsWith("PT")) {
                    XePhoThong x = XePhoThong.parse(line);
                    if (x != null) temp2.add(x);
                }
            }
            if(temp1!=null)
                danhSachSieuXe =temp1;
            if(temp2!=null)
                danhSachXePT=temp2;
        } catch (Exception e) {
            System.out.println("Loi doc file: " + e.getMessage());
        }
    }




}
