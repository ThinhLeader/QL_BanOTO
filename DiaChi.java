

public class DiaChi {
    private String duong;
    private String phuong;
    private String tTPho;
    
    public DiaChi(){}

    public DiaChi(String duong, String phuong, String tTPho){
        this.duong = duong;
        this.phuong = phuong;
        this.tTPho = tTPho;
    }
    //nhap
    public void nhap(){  
        System.out.print("Nhap ten duong: ");
        this.duong = Input.sc.nextLine();
        System.out.print("Nhap ten phuong: ");
        this.phuong = Input.sc.nextLine();
        System.out.print("Nhap ten tinh hoac thanh pho: ");
        this.tTPho = Input.sc.nextLine();
    }
    //xuat
    public void xuat(){
        System.out.println("Ten duong: "+duong);
        System.out.println("Ten phuong: "+phuong);
        System.out.println("Ten tinh/TPho: "+tTPho);
    }    
    //getter
    public String getDuong() {
        return duong;
    }
    public String getPhuong() {
        return phuong;
    }
    public String gettTPho() {
        return tTPho;
    }
    //setter
    public void setDuong(String duong) {
        this.duong = duong;
    }
    public void setPhuong(String phuong) {
        this.phuong = phuong;
    }
    public void settTPho(String tTPho) {
        this.tTPho = tTPho;
    }
    @Override
    public String toString() {
    return duong + ", " + phuong + ", " + tTPho;
}
}
