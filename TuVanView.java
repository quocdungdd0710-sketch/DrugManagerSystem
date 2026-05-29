package security;

import model.Thuoc;
import model.TrieuChung;
import java.util.List;

public class GoiYTrieuChung implements ITuVanStrategy {
    
    @Override
    public List<Thuoc> suggestMedicine(List<TrieuChung> symptoms) {
        // [Miêu tả]: Duyệt qua DB, lọc các thuốc có chỉ định điều trị trùng với danh sách triệu chứng.
  
        return null;
    }

    @Override
    public String checkDrugInteractions(List<Thuoc> medicines) {
        return ""; // Không xử lý chính tại lớp này
    }

    public List<Thuoc> filterBySymptoms(List<TrieuChung> symptoms) {
        // [Miêu tả]: Bộ lọc nâng cao loại bỏ thuốc trùng lặp hoạt chất hoặc quá liều.
    
        return null;
    }
}