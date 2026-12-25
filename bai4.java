package chuong2;

import java.util.Scanner;

public class bai4 {
    private String ten;
    private double diemToan;
    private double diemHoa;

    public bai4(String ten, double diemToan, double diemHoa) {
        this.ten = ten;
        this.diemToan = diemToan;
        this.diemHoa = diemHoa;
    }

    public double tinhDiemTrungBinh() {
        return (diemToan + diemHoa) / 2.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ten sinh vien: ");
        String ten = sc.nextLine();
        System.out.print("Nhap diem Toan: ");
        double toan = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Nhap diem Hoa: ");
        double hoa = Double.parseDouble(sc.nextLine().trim());

        bai4 sv = new bai4(ten, toan, hoa);
        System.out.printf("Sinh vien: %s | Diem trung binh: %.2f%n", sv.ten, sv.tinhDiemTrungBinh());
        sc.close();
    }
}
