public class Account_Bai2 {

    // Thuộc tính
    private String username;
    private String password;
    private String email;

    // Constructor
    public Account_Bai2(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }

    // Phương thức đổi mật khẩu
    public void doiMatKhau(String matKhauMoi) {
        this.password = matKhauMoi;
        System.out.println("Đổi mật khẩu thành công!");
    }

    // Phương thức hiển thị thông tin (ẩn mật khẩu)
    public void hienThiThongTin() {
        System.out.println("Username: " + username);
        System.out.println("Email: " + email);
        System.out.println("Mật khẩu: ********");
        System.out.println("----------------------");
    }
}
