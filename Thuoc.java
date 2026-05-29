package model;
import java.util.List;

public abstract class NhanVien {
	protected String role;
	public NhanVien() {};
	public NhanVien(String role) {
		this.role = role;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}

}
