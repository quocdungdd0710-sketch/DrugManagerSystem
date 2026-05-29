package controller;


import model.Thuoc;
import java.util.List;

import security.*;

public class TuVanController {
    private ITuVanStrategy adviseStrategy;

    public TuVanController(ITuVanStrategy strategy) {
        this.adviseStrategy = strategy;
    }

    public void suggestedMedicines(List<Thuoc> list) {
        // [Miêu tả]: Đẩy danh sách thuốc đã gợi ý từ core ra ngoài màn hình View.

    }

    public List<String> checkDrugInteractions(List<Thuoc> medicines) {
        // [Miêu tả]: Thực thi chiến lược kiểm tra tương tác thuốc và trả về danh sách cảnh báo văn bản.
      
        return null;
    }

    public String returnWarnings() {
        // [Miêu tả]: Trả về chuỗi tổng hợp các cảnh báo nghiêm trọng phục vụ in ấn phiếu tư vấn.
      
        return null;
    }
}