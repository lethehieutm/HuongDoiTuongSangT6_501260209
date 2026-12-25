package chuong2;

import java.util.Scanner;

public class bai2 {
    private String hoTen;
    private String cccd;

    public bai2() {
        this.hoTen = "";
        this.cccd = "";
    }

    public bai2(String hoTen, String cccd) {
        this.hoTen = hoTen;
        this.cccd = cccd;
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ho ten nhan vien: ");
        this.hoTen = sc.nextLine();
        System.out.print("Nhap so CCCD: ");
        this.cccd = sc.nextLine();
    }

    public void xuat() {
        System.out.println("Ho ten: " + hoTen + " | CCCD: " + cccd);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        bai2 emp = new bai2();
        emp.nhap(sc);
        emp.xuat();
        sc.close();
    }
}
