/**
 * 
 */
package IUH.FIT.OOP;

import java.util.Scanner;

/*@description testHinhChuNhat.java - TODO
@author ADMIN
@version 1.0
@created Aug 23, 2025 7:19:48 PM
*/

public class testHinhChuNhat {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		//Khai báo biến chiều dài và chiều rộng
		double cDai, cRong;
		
		
		//Tạo đối tượng hình chữ nhật
		HinhChuNhat hcn = new HinhChuNhat( -100, -50);
		
		
		//Nhập chiều dài và chiều rộng từ bàn phím
		System.out.println("Nhap chieu dai: ");
		cDai = sc.nextDouble();
		hcn.setChieuDai(cDai);
		
		
		//Nhập chiều rộng từ bàn phím
		System.out.println("Nhap chieu rong: ");
		cRong = sc.nextDouble();
		hcn.setChieuRong(cRong);
		
		
		//Tính chu vi và diện tích hình chữ nhật
		System.out.println("Chu vi hinh chu nhat: " + hcn.tinhChuVi());
		System.out.println("Dien tich hinh chu nhat: " + hcn.tinhDienTich());
		System.out.println(hcn.toString());
		
		sc.close();
		}
}
