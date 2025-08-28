/**
 * 
 */
package IUH.FIT.OOP;

/*@description HinhChuNhat.java - TODO
@author ADMIN
@version 1.0
@created Aug 23, 2025 7:18:06 PM
*/


public class HinhChuNhat {
	private double chieuDai;
	private double chieuRong;
	
	public HinhChuNhat() {
		this(0.0, 0.0);
	}
	
	//Create a constructor
	public HinhChuNhat(double chieuDai, double chieuRong) {
		this.chieuDai = chieuDai;
		this.chieuRong = chieuRong;
		if( this.chieuDai < 0 || this.chieuRong < 0) {
			throw new IllegalArgumentException("Chiều dài hoặc chiều rộng không hợp lệ rồi !\n");
		}
	}
	
	//Set and Get methods
	public double getChieuDai() { // Lay chieuDai
		if(chieuDai < 0) {
			throw new IllegalArgumentException("Chiều dài không hợp lệ rồi !\n");
		}
		return chieuDai;
	}
	
	public void setChieuDai(double chieuDai) { // Dat chieuDai
		this.chieuDai = chieuDai;
		if(this.chieuDai < 0) {
			throw new IllegalArgumentException("Chiều dài không hợp lệ rồi !\n");
		}
	}
	
	public double getChieuRong() {// Lay chieuRong
		if(chieuRong < 0 ){
			throw new IllegalArgumentException("Chiều rộng không hợp lệ rồi !\n");
		}
		return chieuRong;
	}
	
	public void setChieuRong(double chieuRong) { // Dat chieuRong
		this.chieuRong = chieuRong;
		if(this.chieuRong < 0) {
			throw new IllegalArgumentException("Chiều rộng không hợp lệ rồi !\n");
		}
	}
	
	//Tính chu vi và diện tích
	
	public double tinhChuVi() {
		return 2 * (chieuDai + chieuRong);
	}
	
	public double tinhDienTich() {
		return chieuDai * chieuRong;
	}
	
	
	public String toString() {
		return "HinhChuNhat [chieuDai=" + chieuDai + ", chieuRong=" + chieuRong + "]";
	}


}
