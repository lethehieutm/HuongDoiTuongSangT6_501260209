package chuong2;

public class bai12 {
    private double chieuDai = 1.0;
    private double chieuRong = 1.0;

    public bai12() {
    }

    public bai12(double chieuDai, double chieuRong) {
        setChieuDai(chieuDai);
        setChieuRong(chieuRong);
    }

    public double getChieuDai() {
        return chieuDai;
    }

    public void setChieuDai(double chieuDai) {
        if (chieuDai > 0) {
            this.chieuDai = chieuDai;
        } else {
            System.out.println("Loi: Chieu dai phai lon hon 0!");
        }
    }

    public double getChieuRong() {
        return chieuRong;
    }

    public void setChieuRong(double chieuRong) {
        if (chieuRong > 0) {
            this.chieuRong = chieuRong;
        } else {
            System.out.println("Loi: Chieu rong phai lon hon 0!");
        }
    }

    public double tinhChuVi() {
        return 2 * (chieuDai + chieuRong);
    }

    public double tinhDienTich() {
        return chieuDai * chieuRong;
    }

    public boolean kiemTraHinhVuong() {
        return chieuDai == chieuRong;
    }

    public static void main(String[] args) {
        bai12 hcn1 = new bai12();
        System.out.println("HCN mac dinh - Chu vi: " + hcn1.tinhChuVi()
                + ", Dien tich: " + hcn1.tinhDienTich()
                + ", Hinh vuong? " + hcn1.kiemTraHinhVuong());

        bai12 hcn2 = new bai12(6.0, 4.0);
        System.out.println("HCN (6x4) - Chu vi: " + hcn2.tinhChuVi()
                + ", Dien tich: " + hcn2.tinhDienTich()
                + ", Hinh vuong? " + hcn2.kiemTraHinhVuong());
    }
}
