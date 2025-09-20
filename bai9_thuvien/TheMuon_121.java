package bai9_thuvien;

import javax.swing.*;

public class TheMuon_121 {
    String soPhieuMuon_121;
    String ngayMuon_121;
    String hanTra_121;
    String tenSach_121;
    SinhVien_121 sinhVien_121;

    public void nhapThongTin_121() {
        soPhieuMuon_121 = JOptionPane.showInputDialog("Nhap so phieu muon: ");
        ngayMuon_121 = JOptionPane.showInputDialog("Nhap ngay muon (dd/MM/yyyy): ");
        hanTra_121 = JOptionPane.showInputDialog("Nhap han tra (dd/MM/yyyy): ");
        tenSach_121 = JOptionPane.showInputDialog("Nhap ten sach: ");

        sinhVien_121 = new SinhVien_121();
        JOptionPane.showMessageDialog(null, "Nhap thong tin sinh vien muon sach:");
        sinhVien_121.nhapThongTin_121();
    }

    public String hienThiThongTin_121() {
        return "So phieu: " + soPhieuMuon_121 +
                ", Ngay muon: " + ngayMuon_121 +
                ", Han tra: " + hanTra_121 +
                ", Ten sach: " + tenSach_121 + "\n" +
                sinhVien_121.hienThiThongTin_121();
    }

    // Kiem tra han tra co phai cuoi thang khong (ngay = 30 hoặc 31)
    public boolean isHanCuoiThang_121() {
        if (hanTra_121 == null || hanTra_121.isEmpty()) return false;
        try {
            String[] parts = hanTra_121.split("/");
            int ngay_121 = Integer.parseInt(parts[0]);
            return (ngay_121 == 30 || ngay_121 == 31);
        } catch (Exception e) {
            return false;
        }
    }
}
