package LEC10;

import java.util.Scanner;

public class Processor {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DanhSachSinhVien ds = new DanhSachSinhVien();

        int t;
        do {
            System.out.println("============================");
            System.out.println("CHON CHUC NANG:");
            System.out.println("1. Nhap sinh vien Luat");
            System.out.println("2. Nhap sinh vien Ke toan");
            System.out.println("3. Xuat danh sach sinh vien");
            System.out.println("4. Cap nhat ma sinh vien");
            System.out.println("5. Xet hoc bong");
            System.out.println("6. Xoa sinh vien theo ma");
            System.out.println("7. Tim kiem sinh vien theo ma");
            System.out.println("0. Thoat");
            System.out.println("============================");
            t = sc.nextInt();

            switch (t) {
                case 1: {
                    SinhVien sv = new Luat();
                    sv.nhapThongTin();
                    ds.themDanhSach(sv);
                    System.out.println(">> Da them sinh vien Luat vao danh sach!");
                    break;
                }
                case 2: {
                    SinhVien sv = new KeToan();
                    sv.nhapThongTin();
                    ds.themDanhSach(sv);
                    System.out.println(">> Da them sinh vien Ke toan vao danh sach!");
                    break;
                }
                case 3:
                    System.out.println("===== DANH SACH SINH VIEN =====");
                    ds.xuatDanhSach();
                    break;
                case 4:
                    System.out.print("Nhap ma sinh vien can cap nhat: ");
                    int id = sc.nextInt();
                    SinhVien svCapNhat = ds.timKiem(id);
                    if (svCapNhat != null) {
                        System.out.print("Nhap ma moi: ");
                        int newID = sc.nextInt();
                        svCapNhat.capNhatThongTin(newID);
                        System.out.println(">> Cap nhat thanh cong!");
                    } else {
                        System.out.println("Khong tim thay sinh vien!");
                    }
                    break;
                case 5:
                    for (SinhVien sv : ds.getDanhSachSV()) {
                        System.out.println(sv.getHoVaTen() + " - Hoc bong: " + sv.xetHocBong());
                    }
                    break;
                case 6:
                    System.out.print("Nhap ma sinh vien can xoa: ");
                    int maXoa = sc.nextInt();
                    if (ds.xoaSinhVien(maXoa)) {
                        System.out.println(">> Xoa thanh cong!");
                    } else {
                        System.out.println("Khong tim thay sinh vien!");
                    }
                    break;
                case 7:
                    System.out.print("Nhap ma sinh vien can tim: ");
                    int maTim = sc.nextInt();
                    SinhVien svTim = ds.timKiem(maTim);
                    if (svTim != null) {
                        System.out.println(">> Da tim thay:");
                        svTim.xuatThongTin();
                    } else {
                        System.out.println("Khong tim thay sinh vien!");
                    }
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh...");
                    break;
                default:
                    System.out.println("Nhap sai, vui long chon lai!");
                    break;
            }
        } while (t != 0);
    }
}
