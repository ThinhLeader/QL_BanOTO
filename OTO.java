
    public abstract class OTO {
        protected String maXe;
        protected String tenXe;
        protected double giaGoc;
        protected String hang;
        protected int namSanXuat;
        public OTO(){}

        public OTO(String maXe, String tenXe, double giaGoc, String hang, int namSanXuat){
            this.maXe = maXe;
            this.tenXe = tenXe;
            this.giaGoc =giaGoc;
            this.hang = hang;
            this.namSanXuat = namSanXuat;
        }
        //ham nhap
        public void nhap(){
            while (true) {
                System.out.print("Nhap vao ma xe: ");
                this.maXe = Input.sc.nextLine().toUpperCase();
                if (!maXe.toUpperCase().startsWith("XE")) {
                    System.out.println("Phai bat dau voi XE!!");
                }else break;
                
            }
            System.out.print("Nhap ten xe: ");
            this.tenXe = Input.sc.nextLine();
            System.out.print("Nhap gia goc: ");
            this.giaGoc = Input.sc.nextDouble();
            Input.sc.nextLine();
            System.out.print("Nhap hang xe: ");
            this.hang = Input.sc.nextLine();
            this.namSanXuat = Input.nhapNam("Nam san xuat: ");
            Input.sc.nextLine();
        }
        //ham xuat
        public void xuat(){
            System.out.println("Ma xe: "+maXe);
            System.out.println("Ten xe: "+tenXe);
            System.out.println("Gia goc: "+giaGoc);
            System.out.println("Hang: "+hang);
            System.out.println("Nam san xuat: "+namSanXuat);
        }
        //getter
        public String getMaXe() {
            return maXe;
        }
        public String getTenXe() {
            return tenXe;
        }
        public double getGiaGoc() {
            return giaGoc;
        }
        public String getHang() {
            return hang;
        }
        public int getNamSanXuat() {
            return namSanXuat;
        }
        //setter
        public void setMaXe(String maXe) {
            this.maXe = maXe;
        }
        public void setTenXe(String tenXe) {
            this.tenXe = tenXe;
        }
        public void setGiaGoc(double giaGoc) {
            this.giaGoc = giaGoc;
        }
        public void setHang(String hang) {
            this.hang = hang;
        }
        public void setNamSanXuat(int namSanXuat) {
            this.namSanXuat = namSanXuat;
        }
        
        public void hienThiBang(){
            System.out.printf("%-10s %-25s %-20s %-10d %-10d\n",
                                maXe,tenXe,giaGoc,hang,namSanXuat);
        }
        public abstract double tinhGiaBan();

        public String toDataString() {
            return String.join("|",
                    maXe,
                    tenXe,
                    String.valueOf(giaGoc),
                    hang,
                    String.valueOf(namSanXuat)
            );
        }

        public void fromDataString(String[] arr) {
            this.maXe = arr[1];
            this.tenXe = arr[2];
            this.giaGoc = Double.parseDouble(arr[3]);
            this.hang = arr[4];
            this.namSanXuat = Integer.parseInt(arr[5]);
        }
    }
