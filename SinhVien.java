/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LEC10;

import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public abstract class SinhVien {

    private int maSinhVien;
    private String hoVaTen;
    private String khoa;
    private float diemTB;
    Scanner sc = new Scanner(System.in);

    public void nhapThongTin() {
        System.out.print("Nhap ma sinh vien: ");
        maSinhVien = sc.nextInt();
        sc.nextLine();
        System.out.print("Nhap ho va ten: ");
        hoVaTen = sc.nextLine();
        System.out.print("Nhap khoa: ");
        khoa = sc.nextLine();
        System.out.print("Nhap diem trung binh: ");
        diemTB = sc.nextFloat();
    }

    public void capNhatThongTin(int maSinhVien) {
        this.maSinhVien = maSinhVien;
    }

    public void xuatThongTin() {
        System.out.println("======THONG TIN SINH VIEN======");
        System.out.println("Ma sinh vien: " + maSinhVien);
        System.out.println("Ho va ten : " + hoVaTen);
        System.out.println("Khoa: " + khoa);
        System.out.println("Diem trung binh: " + diemTB);
    }

    public abstract String xetHocBong();

    public String getHoVaTen() {
        return hoVaTen;
    }

    public String getKhoa() {
        return khoa;
    }
    

    public void setHoVaTen(String hoVaTen) {
        this.hoVaTen = hoVaTen;
    }

    public int getMaSinhVien() {
        return maSinhVien;
    }

    public void setMaSinhVien(int maSinhVien) {
        this.maSinhVien = maSinhVien;
    }

    public void setKhoa(String khoa) {
        this.khoa = khoa;
    }

    public float getDiemTB() {
        return diemTB;
    }

}
