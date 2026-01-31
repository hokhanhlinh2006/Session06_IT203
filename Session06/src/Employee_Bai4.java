public class Employee_Bai4 {

    private String maNV;
    private String tenNV;
    private double luong;

    public Employee_Bai4() {
        this.maNV = "Chưa có";
        this.tenNV = "Chưa có";
        this.luong = 0;
    }

    public Employee_Bai4(String maNV, String tenNV) {
        this.maNV = maNV;
        this.tenNV = tenNV;
        this.luong = 0;
    }

    public Employee_Bai4 (String maNV, String tenNV, double luong) {
        this.maNV = maNV;
        this.tenNV = tenNV;
        this.luong = luong;
    }
    public void hienThiThongTin() {
        System.out.println("Mã NV: " + maNV);
        System.out.println("Tên NV: " + tenNV);
        System.out.println("Lương: " + luong);
        System.out.println("----------------------");
    }

    public static void main(String[] args) {

        Employee_Bai4 nv1 = new Employee_Bai4();
        Employee_Bai4 nv2 = new Employee_Bai4("NV01", "Nguyễn Văn A");
        Employee_Bai4 nv3 = new Employee_Bai4("NV02", "Trần Thị B", 15000000);

        nv1.hienThiThongTin();
        nv2.hienThiThongTin();
        nv3.hienThiThongTin();
    }
}
