package chuong2;

public class bai13 {
    private String maNhanVien;
    private String hoTen;
    private double luongCoBan;
    private int soNgayCong;

    public bai13(String maNhanVien, String hoTen, double luongCoBan, int soNgayCong) {
        this.maNhanVien = maNhanVien;
        this.hoTen = hoTen;
        setLuongCoBan(luongCoBan);
        setSoNgayCong(soNgayCong);
    }

    public String getMaNhanVien() {
        return maNhanVien;
    }

    public void setMaNhanVien(String maNhanVien) {
        this.maNhanVien = maNhanVien;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public double getLuongCoBan() {
        return luongCoBan;
    }

    public void setLuongCoBan(double luongCoBan) {
        if (luongCoBan > 0) {
            this.luongCoBan = luongCoBan;
        } else {
            System.out.println("Loi: Luong co ban phai lon hon 0!");
        }
    }

    public int getSoNgayCong() {
        return soNgayCong;
    }

    public void setSoNgayCong(int soNgayCong) {
        if (soNgayCong >= 0 && soNgayCong <= 31) {
            this.soNgayCong = soNgayCong;
        } else {
            System.out.println("Loi: So ngay cong chi tu 0 den 31!");
        }
    }

    public double tinhLuongThucLinh() {
        return luongCoBan * soNgayCong / 26.0;
    }

    public void hienthi() {
        System.out.printf("Ma NV: %s | Ho ten: %s | Luong CB: %.0f | Ngay cong: %d | Luong thuc linh: %.2f%n",
                maNhanVien, hoTen, luongCoBan, soNgayCong, tinhLuongThucLinh());
    }

    public static void main(String[] args) {
        bai13 nv = new bai13("NV01", "Le The Hieu", 10400000, 24);
        nv.hienthi();
    }
}
