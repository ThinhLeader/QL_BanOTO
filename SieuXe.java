public class SieuXe extends OTO{
    private int tocDoToiDa;
    private int maLuc;
    public SieuXe(){
        super();
    }
    public SieuXe(String maXe, String tenXe, double giaGoc,String hang, int namSanXuat){
        super(maXe, tenXe, giaGoc, hang, namSanXuat);
    }
    public SieuXe(String maXe, String tenXe, double giaGoc,String hang, int namSanXuat, int tocDoToiDa, int maLuc){
        super(maXe, tenXe, giaGoc, hang, namSanXuat);
        this.tocDoToiDa = tocDoToiDa;
        this.maLuc = maLuc;
    }
    public void nhap() {
        super.nhap();
        System.out.print("Nhap toc do toi da: ");
        this.tocDoToiDa = Input.sc.nextInt();
        System.out.print("Nhap ma luc: ");
        this.maLuc = Input.sc.nextInt();
        Input.sc.nextLine();
    }

    public void xuat() {
        super.xuat();
        System.out.println("Toc do toi da: "+tocDoToiDa);
        System.out.println("Ma luc cua xe: "+maLuc);
    }
    //getter
    public String getMaXe() {
        return super.getMaXe();
    }

    public String getTenXe() {
        return super.getTenXe();
    }
  
    public double getGiaGoc() {
        return super.getGiaGoc();
    }

    public String getHang() {
        return super.getHang();
    }
    public int getNamSanXuat() {
        return super.getNamSanXuat();
    }
    public int getTocDoToiDa() {
        return tocDoToiDa;
    }
    public int getMaLuc() {
        return maLuc;
    }
    //setter
    public void setMaXe(String maXe) {
        super.setMaXe(maXe);
    }
    public void setTenXe(String tenXe) {
        super.setTenXe(tenXe);
    }
    public void setGiaGoc(double giaGoc) {
        super.setGiaGoc(giaGoc);
    }
    public void setHang(String hang) {
        super.setHang(hang);
    }
    public void setNamSanXuat(int namSanXuat) {
        super.setNamSanXuat(namSanXuat);
    }
    public void setTocDoToiDa(int tocDoToiDa) {
        this.tocDoToiDa = tocDoToiDa;
    }
    public void setMaLuc(int maLuc) {
        this.maLuc = maLuc;
    }
    @Override
        public void hienThiBang(){
                System.out.printf("%-10s %-15s %-10.1f %-10s %-15d %-15s %-15d %-10.1f\n",
                      getMaXe(), getTenXe(), getGiaGoc(), getHang(), getNamSanXuat(),
                      getTocDoToiDa(), getMaLuc(),tinhGiaBan());
        }
    @Override
        public double tinhGiaBan(){
            if (maLuc<100) 
                return giaGoc*200000;
            else{
                if (maLuc <500) 
                    return giaGoc * 500000;  
                else   
                    return giaGoc *700000;
            }

        }
    @Override
    public String toDataString() {
        return "SX|" + super.toDataString() + "|" + tocDoToiDa + "|" + maLuc;
    }

    public static SieuXe parse(String line) {
        try {
            String[] arr = line.split("\\|");
            SieuXe s = new SieuXe();
            s.fromDataString(arr); 
            s.tocDoToiDa = Integer.parseInt(arr[6]);
            s.maLuc = Integer.parseInt(arr[7]);
            return s;
        } catch (Exception e) {
            return null;
        }
    }

    
}
