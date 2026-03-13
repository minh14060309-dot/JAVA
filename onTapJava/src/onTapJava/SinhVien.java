package onTapJava;

import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

import Utils.kiemTra;

public class SinhVien {
	private String MSV;
	private String HoVaTen;
	private Date NgayThangNam;
	private String Nganh;
	private double DiemTrungBinh;
	private String Lop;
	Scanner sc=new Scanner(System.in);
	
	public SinhVien() {}
	
	
	public String getMSV() {
		return MSV;
	}



	public String getHoVaTen() {
		return HoVaTen;
	}



	public Date getNgayThangNam() {
		return NgayThangNam;
	}



	public String getNganh() {
		return Nganh;
	}



	public double getDiemTrungBinh() {
		return DiemTrungBinh;
	}



	public String getLop() {
		return Lop;
	}



	public void setMVS(String mVS) {
		MSV = mVS;
	}



	public void setHoVaTen(String hoVaTen) {
		HoVaTen = hoVaTen;
	}



	public void setNgayThangNam(Date ngayThangNam) {
		NgayThangNam = ngayThangNam;
	}



	public void setNganh(String nganh) {
		Nganh = nganh;
	}



	public void setDiemTrungBinh(double diemTrungBinh) {
		DiemTrungBinh = diemTrungBinh;
	}



	public void setLop(String lop) {
		Lop = lop;
	}



	public SinhVien (String MSV,String HoVaTen,Date NgayThangNam
			,String Nganh,double diem,String lop) {
		this.MSV=MSV;
		this.HoVaTen=HoVaTen;
		this.NgayThangNam=NgayThangNam;
		this.Nganh=Nganh;
		this.DiemTrungBinh=diem;
		this.Lop=lop;
		
	}
	public void inThongTin() {
		
			System.out.println("MSV:"+this.getMSV()+
					" HoVaTen:"+this.getHoVaTen()+
					" NgayThangNam:"+this.getNgayThangNam()+
					" Nganh:"+getNganh()+
					" Diem:"+getDiemTrungBinh()+
					" Lop:"+getLop());
	}
	public SinhVien nhapSinhVien() {
		 System.out.print("Ngành (CNTT/KTPM): ");
         String nganh = sc.nextLine();
         if(!kiemTra.kiemTraNganh(nganh))
         {
        	 System.out.print("Ngành không hợp lệ!");
        	return null;
         }
    	 System.out.print("Mã SV: ");
         String mSV = sc.nextLine();
         if(!kiemTra.kiemTraMSV(mSV, nganh)) {
        	 System.out.print("MSV không hợp lệ!");
        	 return null;
         }
         System.out.print("Họ tên: ");
         String hoVaTen = sc.nextLine();
         hoVaTen=kiemTra.chuanHoaTen(hoVaTen);
         System.out.print("Ngày sinh (MM/dd/yyyy): ");
         String ngayThangNam = sc.nextLine();
         Date ngaySinh=null;
         try {
        	 SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
        	    sdf.setLenient(false);
        	    java.util.Date utilDate = sdf.parse(ngayThangNam);
        	    ngaySinh = new java.sql.Date(utilDate.getTime());
        	    if (kiemTra.kiemTraNgaySinh(ngaySinh)) {
        	        if (!kiemTra.kiemTraTuoi(ngaySinh)) {
        	            return null;
        	        }
        	    }		
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			System.out.print("sai gi vay chời");
			e.printStackTrace();
		}
         System.out.print("Điểm TB: ");
         double diemTB = Double.parseDouble(sc.nextLine());
         if(!kiemTra.kiemTraDiem(diemTB)) {
        	 System.out.print("Điểm không hợp lệ!");
         }
         System.out.print("Lớp: ");
         String lop = sc.nextLine();
         SinhVien a=new SinhVien(mSV, hoVaTen, ngaySinh, nganh, diemTB, lop);
         return a;
		
	}
	

}
