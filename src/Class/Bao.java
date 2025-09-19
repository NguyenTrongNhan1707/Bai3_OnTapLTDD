package Class;

import java.util.Scanner;

public class Bao extends TaiLieu{
    private int ngayPhatHanh125;
    public Bao(){

    }
    public Bao(String maTaiLieu125, String tenNXB125, int soBanPH125, int ngayPhatHanh125){
        super(maTaiLieu125,tenNXB125,soBanPH125);
        this.ngayPhatHanh125=ngayPhatHanh125;
    }
    public void nhapThongTin125(Scanner sc){
        super.nhapThongTin125(sc);
        System.out.println("Nhap ngay phat hanh: ");
        ngayPhatHanh125=sc.nextInt();
        sc.nextLine();
    }
    public void hienThiThongTin125(){
        super.hienThiThongTin125();
        System.out.println("\tNgay phat hanh la: "+ngayPhatHanh125);
    }
    

}

