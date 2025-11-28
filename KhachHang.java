public class KhachHang extends Nguoi implements IGiaoDich {
    private String maKH;
    private OTO otoDaMua;
    private String hoaDon;
    public KhachHang(){
        super();
    }

    public KhachHang(String hoTen, String SDT, DiaChi diaChi){
        super(hoTen, SDT, diaChi);
    }
    public KhachHang(String maKH, String hoTen, String SDT, DiaChi diaChi){
        super(hoTen, SDT, diaChi);
        this.maKH = maKH;
    }
    //nhap
    public void nhap(){
        while (true) {
            System.out.print("Nhap vao ma khach hang: ");
            this.maKH =Input.sc.nextLine().toUpperCase();
            if (!maKH.toUpperCase().startsWith("KH")) {
                System.out.println("Khach hang phai bat dau voi tu khoa KH!!");  
            }else break;  
        }
        super.nhap();
    }
    //xuat
    public void xuat(){
        System.out.println("===================");
        System.out.println("Ma Khach hang: "+maKH);
        super.xuat();
        System.out.println("======================");
    }
    //getter
    public String getMaKH() {
        return maKH;
    }
    public String getHoTen() {
        return super.getHoTen();
    }
    
    public String getSDT() {
        return super.getSDT();
    }
    public DiaChi getDiaChi() {
        return super.getDiaChi();
    }
    //setter
    public void setMaKH(String maKH) {
        this.maKH = maKH;
    }
    
    public void setHoTen(String hoTen) {
        super.setHoTen(hoTen);
    }
    public void setSDT(String sDT) {
        super.setSDT(sDT);
    }
    public void setDiaChi(DiaChi diaChi) {
        super.setDiaChi(diaChi);
    }
    @Override
    public void muaXe(OTO oto){
        otoDaMua = oto;
        hoaDon = "=======Hoa Don========\n";
        hoaDon+= "Ma khach hang: "+maKH+"\n";
        hoaDon+= "Khach hang: "+hoTen+"\n";
        hoaDon+= "So dien thoai: "+SDT+"\n";
        hoaDon+= "Dia chi: "+this.getDiaChi().toString()+"\n";
        hoaDon+="=========================\n";

        if (oto instanceof SieuXe sx) {
            hoaDon+= "loai xe: Sieu xe\n";
            hoaDon+= "Ma xe: "+sx.getMaXe()+"\n";
            hoaDon+= "Ten xe: "+sx.getTenXe()+"\n";
            hoaDon+= "Gia goc: "+sx.getGiaGoc()+"\n";
            hoaDon+= "Hang: "+sx.getHang()+"\n";
            hoaDon+= "Nam san xuat: "+sx.getNamSanXuat()+"\n";
            hoaDon+= "Toc do toi da: "+sx.getTocDoToiDa()+"\n";
            hoaDon+= "Ma luc: "+sx.getMaLuc()+"\n";
        }
        else if (oto instanceof XePhoThong spt) {
            hoaDon+= "loai xe: Sieu xe\n";
            hoaDon+= "Ma xe: "+spt.getMaXe()+"\n";
            hoaDon+= "Ten xe: "+spt.getTenXe()+"\n";
            hoaDon+= "Gia goc: "+spt.getGiaGoc()+"\n";
            hoaDon+= "Hang: "+spt.getHang()+"\n";
            hoaDon+= "Nam san xuat: "+spt.getNamSanXuat()+"\n";
            hoaDon+= "Loai hop so: "+spt.getLoaiHopSo()+"\n";
            hoaDon+= "Tieu hao nhien lieu(Tren 100Km): "+spt.getTieuHaoNL()+"\n";
            
        }
    }
    @Override
    public void thanhToan(){
        if (otoDaMua == null) {
            System.out.println("Chua co xe o trong gio hang");
            return;
        }
        System.out.println("Da thanh toan thanh cong: ");
    }
    @Override
    public void xemHoaDon(){
        if (hoaDon == null) {
            System.out.println("Khong co hoa don");
            return;
        }
        System.out.println(hoaDon);
    }
    @Override
    public void hienThiBang() {
    System.out.printf("%-10s %-20s %-15s %-40s\n", 
        getMaKH(), getHoTen(), SDT, 
        diaChi.getDuong() + ", " + diaChi.getPhuong() + ", " + diaChi.gettTPho());
    }
    @Override
    public String toDataString() {
        return "KH|" + maKH + "|" + super.toDataString();
    }

    public static KhachHang parse(String line) {
        try {
            String[] arr = line.split("\\|");
                KhachHang kh = new KhachHang();
                kh.maKH = arr[1];
                kh.fromDataString(arr); 
                return kh;
            } catch (Exception e) {
                System.out.println("Lỗi parse KhachHang: " + e.getMessage());
                return null;
            }
        }

    @Override
    public void fromDataString(String[] arr) {
        super.fromDataString(new String[]{arr[2], arr[3], arr[4], arr[5], arr[6]});
    }


}
