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
public class Luat extends SinhVien {

    private int diemToeic;

    @Override
    public String xetHocBong() {
        if (diemToeic > 700 && diemToeic !=0 && getDiemTB()>=8.5) {
            return "duoc hoc bong";
        } else {
            return "khong duoc hoc bong";
        }
    }

    @Override
    public void capNhatThongTin(int maSinhVien) {
        super.capNhatThongTin(maSinhVien); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    @Override
    public void nhapThongTin() {
        Scanner sc = new Scanner(System.in);
        super.nhapThongTin(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
        System.out.print("Nhap diem toeic: ");
        diemToeic = sc.nextInt();
    }

    @Override
    public void xuatThongTin() {
        super.xuatThongTin(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
        System.out.println("Diem toeic: " + diemToeic);
    }

}
