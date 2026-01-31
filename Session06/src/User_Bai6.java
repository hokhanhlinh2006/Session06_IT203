public class User_Bai6 {

    private int id;
    private String username;
    private String password;
    private String email;

    public User_Bai6(int id, String username, String password, String email) {
        this.id = id;
        this.username = username;
        setPassword(password);
        setEmail(email);
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }


    public void setPassword(String password) {
        if (password != null && !password.trim().isEmpty()) {
            this.password = password;
        } else {
            System.out.println("Mật khẩu không được để trống!");
        }
    }

    public void setEmail(String email) {
        if (email != null && email.contains("@")) {
            this.email = email;
        } else {
            System.out.println("Email không hợp lệ!");
        }
    }

    public void hienThiThongTin() {
        System.out.println("ID: " + id);
        System.out.println("Username: " + username);
        System.out.println("Email: " + email);
        System.out.println("Password: ********");
        System.out.println("----------------------");
    }

    public static void main(String[] args) {

        User_Bai6 u1 = new User_Bai6(1, "linh01", "123456", "linh@gmail.com");
        u1.hienThiThongTin();

        User_Bai6 u2 = new User_Bai6(2, "user02", "abcdef", "user02gmail.com");
        u2.hienThiThongTin();

        User_Bai6 u3 = new User_Bai6(3, "user03", "", "user03@gmail.com");
        u3.hienThiThongTin();
    }
}
