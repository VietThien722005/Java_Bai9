package bai9_thuvien;

import javax.swing.*;
import java.util.ArrayList;

public class bai9_thuvien {
    public static void main(String[] args) {
        ArrayList<TheMuon_121> dsTheMuon_121 = new ArrayList<>();

        while (true) {
            String menu = "===== MENU =====\n" +
                    "1. Nhap danh sach the muon\n" +
                    "2. Hien thi danh sach the muon\n" +
                    "3. Hien thi danh sach sinh vien can tra sach cuoi thang\n" +
                    "4. Thoat\n" +
                    "Nhap lua chon: ";

            int chon_121;
            try {
                chon_121 = Integer.parseInt(JOptionPane.showInputDialog(menu));
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Vui long nhap so hop le!");
                continue;
            }

            switch (chon_121) {
                case 1: {
                    int n = Integer.parseInt(JOptionPane.showInputDialog("Nhap so luong the muon: "));
                    for (int i = 0; i < n; i++) {
                        JOptionPane.showMessageDialog(null, "Nhap thong tin the muon thu " + (i + 1));
                        TheMuon_121 tm = new TheMuon_121();
                        tm.nhapThongTin_121();
                        dsTheMuon_121.add(tm);
                    }
                    break;
                }
                case 2: {
                    StringBuilder sb = new StringBuilder("=== DANH SACH THE MUON ===\n");
                    for (TheMuon_121 tm : dsTheMuon_121) {
                        sb.append(tm.hienThiThongTin_121()).append("\n----------------\n");
                    }
                    JOptionPane.showMessageDialog(null, sb.toString());
                    break;
                }
                case 3: {
                    StringBuilder sb = new StringBuilder("=== DANH SACH SINH VIEN TRA SACH CUOI THANG ===\n");
                    for (TheMuon_121 tm : dsTheMuon_121) {
                        if (tm.isHanCuoiThang_121()) {
                            sb.append(tm.hienThiThongTin_121()).append("\n----------------\n");
                        }
                    }
                    JOptionPane.showMessageDialog(null, sb.toString());
                    break;
                }
                case 4: {
                    JOptionPane.showMessageDialog(null, "Tam biet!");
                    System.exit(0);
                }
                default:
                    JOptionPane.showMessageDialog(null, "Lua chon khong hop le!");
            }
        }
    }
}
