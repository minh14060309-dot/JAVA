package onTapJava;

import java.lang.reflect.Array;
import java.sql.Date;
import java.util.ArrayList;
import onTapJava.SinhVien;
public class QuanLySinhVien {
	ArrayList<SinhVien> danhSach=new ArrayList<>();
	
	public void themSinhVien(SinhVien a) {
		danhSach.add(a);
	}
	
	public void xoaSinhVien(String MSV) {
		for(SinhVien a:this.danhSach) {
			if(a.getMSV().equals(MSV))
				this.danhSach.remove(a);
			break;
		}
	}
	public void suaSinhVien(String MSV,String HoVaTen,Date NgayThangNam
			,String Nganh,double diem,String lop) {
		for(SinhVien a:this.danhSach) {
			if(a.getMSV().equals(MSV))
			{
				a.setHoVaTen(HoVaTen);
				a.setNgayThangNam(NgayThangNam);
				a.setNganh(Nganh);
				a.setDiemTrungBinh(diem);
				a.setLop(lop);
			}
		}
	}
	
	
}
