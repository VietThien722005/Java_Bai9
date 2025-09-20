package bai9_thuvien;

import javax.swing.*;

public class SinhVien_121 {
    String hoTen_121;
    String maSV_121;
    String ngaySinh_121;
    String lop_121;

    public void nhapThongTin_121() {
        hoTen_121 = JOptionPane.showInputDialog("Nhap ho ten sinh vien: ");
        maSV_121 = JOptionPane.showInputDialog("Nhap ma sinh vien: ");
        ngaySinh_121 = JOptionPane.showInputDialog("Nhap ngay sinh (dd/MM/yyyy): ");
        lop_121 = JOptionPane.showInputDialog("Nhap lop: ");
    }

    public String hienThiThongTin_121() {
        return "Ho ten: " + hoTen_121 +
                ", MaSV: " + maSV_121 +
                ", Ngay sinh: " + ngaySinh_121 +
                ", Lop: " + lop_121;
    }
}
