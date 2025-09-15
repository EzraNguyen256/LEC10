package LEC10;

import java.util.ArrayList;
import java.util.Scanner;

public class DanhSachSinhVien {

    private Scanner sc = new Scanner(System.in);
    private ArrayList<SinhVien> danhSachSV = new ArrayList<>();


    public void themDanhSach(SinhVien sv) {
        danhSachSV.add(sv);
    }

    public void xuatDanhSach() {
        if (danhSachSV.isEmpty()) {
            System.out.println("Danh sach trong!");
            return;
        }
        for (SinhVien sv : danhSachSV) {
            sv.xuatThongTin();
            System.out.println("------------------------");
        }
    }


    public void capNhatSinhVien(int maSV, int maMoi) {
        for (SinhVien sv : danhSachSV) {
            if (sv.getMaSinhVien() == maSV) {
                sv.capNhatThongTin(maMoi);
                System.out.println("Cap nhat thanh cong!");
                return;
            }
        }
        System.out.println("Khong tim thay sinh vien co ma: " + maSV);
    }


    public SinhVien timKiem(int maSV) {
        for (SinhVien sv : danhSachSV) {
            if (sv.getMaSinhVien() == maSV) {
                return sv;
            }
        }
        return null;
    }


   public boolean xoaSinhVien(int ma) {
    for (int i = 0; i < danhSachSV.size(); i++) {
        if (danhSachSV.get(i).getMaSinhVien() == ma) {
            danhSachSV.remove(i);
            return true;
        }
    }
    return false;
}


    public void xuatSinhVienHocBong() {
        boolean found = false;
        for (SinhVien sv : danhSachSV) {
            if (sv.xetHocBong().equals("duoc hoc bong")) {
                sv.xuatThongTin();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Khong co sinh vien nao duoc hoc bong.");
        }
    }

    public ArrayList<SinhVien> getDanhSachSV() {
        return danhSachSV;
    }
    
    
}
