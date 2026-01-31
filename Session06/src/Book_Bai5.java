public class Book_Bai5 {

    // Thuộc tính (biến instance)
    private String maSach;
    private String tenSach;
    private String tacGia;
    private double gia;

    // Constructor: tham số trùng tên thuộc tính
    public Book_Bai5(String maSach, String tenSach, String tacGia, double gia) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.tacGia = tacGia;
        this.gia = gia;
    }

    // Phương thức hiển thị thông tin sách
    public void hienThiThongTin() {
        System.out.println("Mã sách: " + maSach);
        System.out.println("Tên sách: " + tenSach);
        System.out.println("Tác giả: " + tacGia);
        System.out.println("Giá: " + gia);
        System.out.println("----------------------");
    }

    // Hàm main để test
    public static void main(String[] args) {

        Book_Bai5 b1 = new Book_Bai5("B01", "Lập trình Java", "Nguyễn Văn A", 120000);
        b1.hienThiThongTin();
    }
}
