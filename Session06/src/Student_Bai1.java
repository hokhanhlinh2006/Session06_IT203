public class Student_Bai1 {

    private String maSV;
    private String hoTen;
    private int namSinh;
    private double diemTB;

    public Student_Bai1(String maSV, String hoTen, int namSinh, double diemTB) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.namSinh = namSinh;
        this.diemTB = diemTB;
    }

    public void hienThiThongTin() {
        System.out.println("Mã SV: " + maSV);
        System.out.println("Họ tên: " + hoTen);
        System.out.println("Năm sinh: " + namSinh);
        System.out.println("Điểm TB: " + diemTB);
        System.out.println("----------------------");
    }

    public static void main(String[] args) {
        Student_Bai1 sv1 = new Student_Bai1("SV001", "Nguyễn Văn A", 2005, 8.2);
        Student_Bai1 sv2 = new Student_Bai1("SV002", "Trần Thị B", 2004, 7.6);

        sv1.hienThiThongTin();
        sv2.hienThiThongTin();
    }
}
