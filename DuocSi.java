package controller;

import model.Kho;
import model.Thuoc;
import model.NhanVien;
import model.NhatKyKho;
import java.util.List;

public class KhoController {
    private Kho kho;

    public KhoController(Kho kho) {
        this.kho = kho;
    }

    public void input(Thuoc id, int quantity, NhanVien nv) {
        kho.addStock(id, quantity);
        
        NhatKyKho log = new NhatKyKho();
        log.setLogId("LOG_IN_" + System.currentTimeMillis());
        log.setType("NHAP");
        log.setQuantity(quantity);
        log.setPerformedBy(nv);
        log.setMedicine(id);
        
        recordLog(log, id, quantity, nv);
    }

    public boolean output(Thuoc id, int quantity, NhanVien nv) {
        if (kho.checkStock(id.getMedicineId()) >= quantity) {
            kho.removeStock(id, quantity);
            
            NhatKyKho log = new NhatKyKho();
            log.setLogId("LOG_OUT_" + System.currentTimeMillis());
            log.setType("XUAT");
            log.setQuantity(quantity);
            log.setPerformedBy(nv);
            log.setMedicine(id);
            
            recordLog(log, id, quantity, nv);
            return true;
        }
        return false;
    }

    public void updateInventory(Thuoc t, int quantity) {
        t.updateQuantity(quantity);
    }

    public void recordLog(NhatKyKho type, Thuoc t, int quantity, NhanVien nv) {
        if (type != null) {
            type.record();
        }
        System.out.println("Hệ thống tự động ghi nhận nhật ký thành công.");
    }

    public int checkInventory(Thuoc id) {
        return kho.checkStock(id.getMedicineId());
    }

    public List<Thuoc> getDrugList() {
        return kho.getMedicineList();
    }
}