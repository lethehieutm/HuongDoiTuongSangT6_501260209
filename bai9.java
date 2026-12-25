package chuong2;

public class bai9 {
    private String tenSp;
    private double donGia;
    private double giamGia;

    public bai9(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    public String getTenSp() {
        return this.tenSp;
    }

    public void setTenSp(String tenSp) {
        this.tenSp = tenSp;
    }

    public double getDonGia() {
        return this.donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public double getGiamGia() {
        return this.giamGia;
    }

    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;
    }

    private double getThueNhapKhau() {
        return donGia * 0.10;
    }

    public void xuat() {
        System.out.println("Ten SP: " + tenSp + " | Don gia: " + donGia
                + " | Giam gia: " + giamGia + " | Thue NK: " + getThueNhapKhau());
    }

    public static void main(String[] args) {
        bai9 sp = new bai9("Ban phim co", 1200000, 100000);
        sp.xuat();
        sp.setDonGia(1350000);
        System.out.println("Sau khi cap nhat don gia: " + sp.getDonGia());
        sp.xuat();
    }
}
