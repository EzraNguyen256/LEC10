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
public class KeToan extends SinhVien {

    private float tinUD;

    @Override
    public void nhapThongTin() {
        super.nhapThongTin();
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap diem tin ung dung: ");
        tinUD = sc.nextFloat();
    }

    @Override
    public String xetHocBong() {
        if (getDiemTB() >= 8.5 && tinUD <= 8.0) {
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
    public void xuatThongTin() {
        super.xuatThongTin(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
        System.out.println("Diem tin ung dung: " + tinUD);
    }

}
