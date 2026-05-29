package model;

import java.util.List;

public class KetQuaTuVan {
    private List<Thuoc> dsGoiY;
    private List<String> dsCanhBao;
    private String mucDo;

    public KetQuaTuVan() {}

    public List<Thuoc> getSuggestion() { return dsGoiY; }
    public List<String> getWarning() { return dsCanhBao; }
    public boolean isSeriousWarning() {
        return "CAO".equalsIgnoreCase(mucDo);
    }
}