package chuong2;

import java.util.Scanner;

public class bai6 {
    public String tenSp;
    public double donGia;
    public double giamGia;

    public double getThueNhapKhau() {
        return donGia * 0.10;
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ten san pham: ");
        tenSp = sc.nextLine();
        System.out.print("Nhap don gia: ");
        donGia = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Nhap giam gia: ");
        giamGia = Double.parseDouble(sc.nextLine().trim());
    }

    public void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue nhap khau: " + getThueNhapKhau());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        bai6 sp = new bai6();
        sp.nhap(sc);
        sp.xuat();
        sc.close();
    }
}
