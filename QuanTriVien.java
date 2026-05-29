package model;

public interface KhoObserver {
	public void update(String event, Object data);
	public void updateInventory(Object data);

}
