package chuong2;

import java.util.Scanner;

public class bai5 {
    int Dai;
    int Rong;

    public bai5() {
        this.Dai = 0;
        this.Rong = 0;
    }

    public bai5(int dai, int rong) {
        this.Dai = dai;
        this.Rong = rong;
    }

    public void nhap_hcn(Scanner sc) {
        System.out.print("Nhap chieu dai: ");
        this.Dai = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Nhap chieu rong: ");
        this.Rong = Integer.parseInt(sc.nextLine().trim());
    }

    public int dien_tich() {
        return Dai * Rong;
    }

    public void isSquare() {
        if (Dai == Rong) {
            System.out.println("Ban Vua Nhap Hinh Vuong");
        } else {
            System.out.println("Ban Vua Nhap Hinh Chu Nhat");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        bai5 hcn = new bai5();
        hcn.nhap_hcn(sc);
        System.out.println("Dien tich HCN = " + hcn.dien_tich());
        hcn.isSquare();
        sc.close();
    }
}
