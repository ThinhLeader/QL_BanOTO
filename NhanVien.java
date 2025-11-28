public class NhanVien extends Nguoi implements ITinhLuong {
    private String maNV;
    private double luongCoBan;
    private String chucVu;

    public NhanVien(){
        super();
    }

    public NhanVien(String hoTen, String SDT, DiaChi diaChi){
        super(hoTen, SDT, diaChi);
    }

    public NhanVien(String maNV, String hoTen, String SDT, DiaChi diaChi, double luongCoBan, String chucVu){
        this.maNV = maNV;
        super(hoTen, SDT, diaChi);
        this.luongCoBan = luongCoBan;
        this.chucVu = chucVu;
    }
    //nhap
    public void nhap(){
        while (true) {
            System.out.print("Nhap ma nhan vien: ");
            this.maNV =Input.sc.nextLine().toUpperCase();
            if (!maNV.toUpperCase().startsWith("NV")) {
                System.out.println("Ma nhan vien phai bat dau voi tu khoa NV!!");
            }else break;
        }
        super.nhap();
        System.out.print("Nhap luong co ban: ");
        this.luongCoBan = Input.sc.nextDouble();
        Input.sc.nextLine();
        while (true) {
            System.out.print("Nhap chuc vu cho nhan vien(Chu, quan ly, nhan vien): ");
            this.chucVu = Input.sc.nextLine().toLowerCase().trim();
                if(this.chucVu.equals("chu") || this.chucVu.equals("quan ly") || this.chucVu.equals("nhan vien") )
                    break;
                else{
                    System.out.println("Chuc vu khong hop le, nhap lai!");
                }
            }    
            
    }
    //xuat
    public void xuat(){
        System.out.println("\n=====================");
        System.out.println("Ma nhan vien: "+maNV);
        super.xuat();
        System.out.println("Luong co ban: "+luongCoBan);
        System.out.println("Chuc vu: "+chucVu);
        System.out.println("========================");
    }
    public String getMaNV() {
        return maNV;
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
    public double getLuongCoBan() {
        return luongCoBan;
    }
    public String getChucVu() {
        return chucVu;
    }
    public void setHoTen(String hoTen) {
        super.setHoTen(hoTen);
    }
    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }
    public void setSDT(String sDT) {
        super.setSDT(sDT);
    }
    public void setDiaChi(DiaChi diaChi) {
        super.setDiaChi(diaChi);
    }
    public void setLuongCoBan(double luongCoBan) {
        this.luongCoBan = luongCoBan;
    }
    public void setChucVu(String chucVu) {
        this.chucVu = chucVu;
    }
    //=========================CAC HAM EXTEND============================
    @Override
    public double tinhLuong(){
        String cv = chucVu.toLowerCase().trim();
        if (chucVu.equals("chu"))
            return luongCoBan *5;
        else if (chucVu.equals("quan ly")) 
            return luongCoBan *3;
        else if (chucVu.equals("nhan vien")) 
            return luongCoBan *2;    
        
        return 0;
    }
    @Override
    public void hienThiBang() {
    System.out.printf("%-10s %-20s %-15s %-40s %-10.1f %-10s %-10.1f\n", 
        getMaNV(), getHoTen(), SDT, 
        diaChi.getDuong() + ", " + diaChi.getPhuong() + ", " + diaChi.gettTPho(), 
        getLuongCoBan(), getChucVu(),tinhLuong());
    }
    @Override
    public String toDataString() {
        return "NV|" +maNV+"|"+ super.toDataString() + "|" + luongCoBan + "|" + chucVu;
    }

    public static NhanVien parse(String line) {
        try {
            String[] arr = line.split("\\|");
            NhanVien nv = new NhanVien();
            nv.fromDataString(arr); 
            nv.maNV = arr[1];
            nv.luongCoBan = Double.parseDouble(arr[7]);
            nv.chucVu = arr[8];
            return nv;
        } catch (Exception e) {
            System.out.println("Lỗi parse NhanVien: " + e.getMessage());
            return null;
        }
    }

    @Override
    public void fromDataString(String[] arr) {
        super.fromDataString(new String[]{arr[2], arr[3], arr[4], arr[5],arr[6]});
    }

}

