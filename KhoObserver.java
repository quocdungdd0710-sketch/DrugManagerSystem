package model;
import java.util.List;

public class DuocSi {
	public DuocSi() {}
	/**
	 * Dua ra thuoc phu hop dua tren trieu chung
	 * @param symptoms
	 * @return
	 */
	public List<Thuoc> recommendMedicine(List<TrieuChung> symptoms){
		//Mieu ta: Tiep nhan trieu chung tu giao dien, loc nhanh cac danh muc thuoc co tac dung tuong duong
		return null;
	}
	/**
	 * Goi y thuoc chi tiet thong qua bo dieu khien he thong
	 */
	public List<Thuoc> syggestMedicine(List<TrieuChung> symptoms){
		//Mieu ta : goi ham xu ly sau tu Controller de ap dung bo loc Strategy toi uu nhat
		return null;
	}
	/**
	 * Kiem tra cheo cac tuong tac cua thuoc dang ke
	 */
	public List<String> checkDrugInteraction(List<Thuoc> medicines){
		//Mieu ta: quet qua danh sach hoat chat cua thuoc duoc chon de tim cap tuong tac bat loi
		
		return null;
	}

}
