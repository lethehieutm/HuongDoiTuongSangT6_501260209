package chuong2;

public class bai11 {
    private String maSanPham;
    private String tenSanPham;
    private double donGia;
    private int soLuongTonKho;

    public bai11(String maSanPham, String tenSanPham, double donGia, int soLuongTonKho) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        setDonGia(donGia);
        setSoLuongTonKho(soLuongTonKho);
    }

    public String getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(String maSanPham) {
        this.maSanPham = maSanPham;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia > 0) {
            this.donGia = donGia;
        } else {
            System.out.println("Loi: Don gia phai lon hon 0!");
        }
    }

    public int getSoLuongTonKho() {
        return soLuongTonKho;
    }

    public void setSoLuongTonKho(int soLuongTonKho) {
        if (soLuongTonKho >= 0) {
            this.soLuongTonKho = soLuongTonKho;
        } else {
            System.out.println("Loi: So luong ton kho khong duoc nho hon 0!");
        }
    }

    public double tinhTongGiaTriTonKho() {
        return donGia * soLuongTonKho;
    }

    public void banHang(int soLuongBan) {
        if (soLuongBan <= 0) {
            System.out.println("So luong ban khong hop le!");
        } else if (soLuongBan <= soLuongTonKho) {
            soLuongTonKho -= soLuongBan;
            System.out.println("Da ban " + soLuongBan + " " + tenSanPham + ". Ton kho con: " + soLuongTonKho);
        } else {
            System.out.println("Het hang! Ton kho chi con " + soLuongTonKho);
        }
    }

    public static void main(String[] args) {
        bai11 sp = new bai11("SP01", "Nuoc ngot", 12000, 20);
        System.out.println("Tong gia tri ton kho: " + sp.tinhTongGiaTriTonKho());
        sp.banHang(5);
        sp.banHang(30);
    }
}
