package Utils;

import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.regex.Pattern;

public class kiemTra {
	public static boolean kiemTraMSV(String MSV,String nganh) {
		if(nganh.equalsIgnoreCase("CNTT")&&MSV.startsWith("455105")
				||nganh.equalsIgnoreCase("KTPM")&&MSV.startsWith("455109"))
				return true;
		return false;
	}
	public static boolean kiemTraDiem(double diem) {
		return diem>=0.0 && diem<=10.0;
	}
	public static boolean kiemTraNganh(String nganh) {
		return nganh.equalsIgnoreCase("CNTT")||nganh.equalsIgnoreCase("KTPM");
	}
	
	public static boolean kiemTraNgaySinh(Date ngaySinh) {
		return Pattern.matches("^\\d{2}/\\d{2}/\\d{4}$",new SimpleDateFormat("MM/dd/yyyy").format(ngaySinh));
	}
	public static String chuanHoaTen(String hoTen) {
	    hoTen = hoTen.trim().toLowerCase();
	    String[] parts = hoTen.split("\\s+");
	    StringBuilder sb = new StringBuilder();
	    for (String p : parts) {
	        sb.append(Character.toUpperCase(p.charAt(0)))
	          .append(p.substring(1))
	          .append(" ");
	    }
	    return sb.toString().trim();
	}
	public static boolean kiemTraTuoi(Date ngaySinh) {
	    Calendar cal = Calendar.getInstance();
	    cal.setTime(ngaySinh);
	    int namSinh = cal.get(Calendar.YEAR);

	    int namHienTai = Calendar.getInstance().get(Calendar.YEAR);
	    int tuoi = namHienTai - namSinh;

	    return tuoi >= 15 && tuoi <= 110;
	}



}
