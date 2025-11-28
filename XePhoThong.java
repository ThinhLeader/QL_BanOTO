public class XePhoThong extends OTO{
    private String loaiHopSo;
    private double tieuHaoNL;
    
    public XePhoThong(){
        super();
    }

    public XePhoThong(String maXe, String tenXe, double giaGoc, String hang, int namSanXuat){
        super(maXe, tenXe, giaGoc, hang, namSanXuat);
    }

    public XePhoThong(String maXe, String tenXe, double giaGoc, String hang, int namSanXuat, String loaiHopSo,double tieuHaoNL){
        super(maXe, tenXe, giaGoc, hang, namSanXuat);
        this.loaiHopSo = loaiHopSo;
        this.tieuHaoNL = tieuHaoNL;

    }
    //nhap
    public void nhap() {
        super.nhap();
        System.out.print("Nhap loai hop so: ");
        this.loaiHopSo = Input.sc.nextLine();
        System.out.print("Nhap muc tieu hao nhien lieu(tren 100km): ");
        this.tieuHaoNL = Input.sc.nextDouble();
        Input.sc.nextLine();
    }
    //xuat
    public void xuat() {
        super.xuat();
        System.out.println("Loai hop so: "+loaiHopSo);
        System.out.println("Muc tieu hao nhien lieu tren 100 KM: "+tieuHaoNL);
    }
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
    public String getLoaiHopSo() {
        return loaiHopSo;
    }
    public double getTieuHaoNL() {
        return tieuHaoNL;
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
    public void setLoaiHopSo(String loaiHopSo) {
        this.loaiHopSo = loaiHopSo;
    }
    public void setTieuHaoNL(double tieuHaoNL) {
        this.tieuHaoNL = tieuHaoNL;
    }
    @Override
        public void hienThiBang(){
                System.out.printf("%-10s %-15s %-10.2f %-10s %-15d %-15s %-15f %-10.1f\n",
                      getMaXe(), getTenXe(), getGiaGoc(), getHang(), getNamSanXuat(),
                      getLoaiHopSo(), getTieuHaoNL(),tinhGiaBan());
        }
    @Override
    public double tinhGiaBan(){
        if (tieuHaoNL<10) 
            return giaGoc*700000;
        if (tieuHaoNL <30) 
            return giaGoc * 500000;  
        if(tieuHaoNL <50)  
            return giaGoc *700000;
        return tieuHaoNL;
    }
    @Override
    public String toDataString() {
        return "PT|" + super.toDataString() + "|" + loaiHopSo + "|" + tieuHaoNL;
    }

    public static XePhoThong parse(String line) {
        try {
            String[] arr = line.split("\\|");
            XePhoThong x = new XePhoThong();
            x.fromDataString(arr); 
            x.loaiHopSo = arr[6];
            x.tieuHaoNL = Double.parseDouble(arr[7]);
            return x;
        } catch (Exception e) {
            return null;
        }
    }

}
