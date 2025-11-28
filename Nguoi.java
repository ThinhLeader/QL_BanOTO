
public class Nguoi {
    protected String hoTen;
    protected String SDT;
    protected DiaChi diaChi;
    public Nguoi(){
        this.diaChi = new DiaChi();
    }

    public Nguoi(String hoTen, String SDT, DiaChi diaChi){
        this.hoTen = hoTen;
        this.SDT = SDT;
        this.diaChi = diaChi;
    }
    //nhap
    public void nhap(){
        System.out.print("Nhap ho & ten: ");
        this.hoTen = Input.sc.nextLine();
        while (true) {
        this.SDT = Input.nhapSDT();
        if (!SDT.startsWith("0")) {
            System.out.println("So dien thoai bat dau bang so 0!!");
        }else break;
        }
        this.diaChi.nhap();
    }
    //xuat
    public void xuat(){
        System.out.println("Ho&Ten: "+hoTen);
        System.out.println("SDT: "+SDT);
        diaChi.xuat();
    }
    //getter
    public String getHoTen() {
        return hoTen;
    }
    public String getSDT() {
        return SDT;
    }
    public DiaChi getDiaChi() {
        return diaChi;
    }
    //setter
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }
    public void setSDT(String sDT) {
        SDT = sDT;
    }
    public void setDiaChi(DiaChi diaChi) {
        this.diaChi = diaChi;
    }
    public void hienThiBang(){
        System.out.printf("%-10s %-25s %-20s\n",
                            hoTen,SDT,diaChi);
    }
    public String toDataString() {
    // Lưu dạng: hoTen;SDT;duong;phuong;tTPho
        return String.join("|",
                hoTen,
                SDT,
                diaChi.getDuong(),
                diaChi.getPhuong(),
                diaChi.gettTPho()
        );
    }

// Nạp dữ liệu từ mảng String
    public void fromDataString(String[] arr) {
        try {
            this.hoTen = arr[0];
            this.SDT = arr[1];
            this.diaChi = new DiaChi(arr[2], arr[3], arr[4]);
        } catch (Exception e) {
            System.out.println("Lỗi fromDataString Nguoi: " + e.getMessage());
        }
    }

    
}

