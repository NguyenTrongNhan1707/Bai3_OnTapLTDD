package TestClass;

import java.util.Scanner;

import Class.QuanLySach;

public class Test {
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    QuanLySach qls=new QuanLySach();
    qls.nhapDanhSachTaiLieu125(sc);
    System.out.println("\nNhap vao loai tai lieu can tim: ");
    String loai=sc.nextLine();
    qls.timKiemtheoloai125(loai);
    System.out.println("\nNhap vao ma tai lieu can tim: ");
    String maTL=sc.nextLine();
    qls.timKiemtheomaTL125(maTL);
}
}
