public class Product_Bai3 {

    private String maSP;
    private String tenSP;
    private double giaBan;

    public Product_Bai3 (String maSP, String tenSP, double giaBan) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        setGiaBan(giaBan);
    }

    public String getMaSP() {
        return maSP;
    }

    public String getTenSP() {
        return tenSP;
    }

    public double getGiaBan() {
        return giaBan;
    }

    public void setGiaBan(double giaBan) {
        if (giaBan > 0) {
            this.giaBan = giaBan;
        } else {
            System.out.println("Giá bán không hợp lệ! Giá phải > 0");
        }
    }

    public void hienThiThongTin() {
        System.out.println("Mã SP: " + maSP);
        System.out.println("Tên SP: " + tenSP);
        System.out.println("Giá bán: " + giaBan);
        System.out.println("----------------------");
    }

    public static void main(String[] args) {

        Product_Bai3 p1 = new Product_Bai3("SP01", "Bàn phím", 350000);
        p1.hienThiThongTin();

        p1.setGiaBan(-100000);

        p1.hienThiThongTin();
    }
}
