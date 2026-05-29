package security;

import model.Thuoc;
import model.TrieuChung;
import java.util.List;

public class CanhBaoTuongTac implements ITuVanStrategy {

    @Override
    public List<Thuoc> suggestMedicine(List<TrieuChung> symptoms) {
        return null; // Không xử lý chính tại lớp này
    }

    @Override
    public String checkDrugInteractions(List<Thuoc> medicines) {
        // [Miêu tả]: So sánh chéo ma trận tương tác của các cặp thuốc trong danh sách chọn.
      
        return null;
    }
}
