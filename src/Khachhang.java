public class Khachhang extends Person {
    private String soTaiKhoan;
    private String diaChi;
    private String soDuTaiKhoan;

    // Constructor mặc định
    public Khachhang() {
        super();
    }

    // Constructor với tham số
    public Khachhang(String hoTen, String gioiTinh, String soTaiKhoan, String diaChi, String soDuTaiKhoan) {
        super(hoTen, gioiTinh);
        this.soTaiKhoan = soTaiKhoan;
        this.diaChi = diaChi;
        this.soDuTaiKhoan = soDuTaiKhoan;
    }

    // Getter và Setter
    public String getSoTaiKhoan() {
        return soTaiKhoan;
    }

    public void setSoTaiKhoan(String soTaiKhoan) {
        this.soTaiKhoan = soTaiKhoan;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getSoDuTaiKhoan() {
        return soDuTaiKhoan;
    }

    public void setSoDuTaiKhoan(String soDuTaiKhoan) {
        this.soDuTaiKhoan = soDuTaiKhoan;
    }

    @Override
    public String toString() {
        return "Khachhang{" +
                "hoTen='" + getHoTen() + '\'' +
                ", gioiTinh='" + getGioiTinh() + '\'' +
                ", soTaiKhoan='" + soTaiKhoan + '\'' +
                ", diaChi='" + diaChi + '\'' +
                ", soDuTaiKhoan='" + soDuTaiKhoan + '\'' +
                '}';
    }

    public String getSoDu() {
        return soDuTaiKhoan;
    }
}
