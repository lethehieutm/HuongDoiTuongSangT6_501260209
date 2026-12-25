package chuong2;

public class bai8 {
    public String tenSp;
    public double donGia;
    public double giamGia;

    public bai8(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    public bai8(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }

    private double getThueThuNhap() {
        return donGia * 0.10;
    }

    public void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue thu nhap: " + getThueThuNhap());
    }

    public static void main(String[] args) {
        bai8 sp1 = new bai8("Laptop Dell", 18000000, 1500000);
        bai8 sp2 = new bai8("Chuot Logitech", 450000);

        System.out.println("=== San pham co giam gia ===");
        sp1.xuat();
        System.out.println("\n=== San pham khong giam gia ===");
        sp2.xuat();
    }
}
