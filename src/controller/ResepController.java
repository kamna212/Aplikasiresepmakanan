package controller;

import java.util.ArrayList;
import model.Resep;

public class ResepController {
    private ArrayList<Resep> daftarResep = new ArrayList<>();

    public void tambahResep(Resep resep) {
        daftarResep.add(resep);
    }

    public void ubahResep(int index, Resep resepBaru) {
        if (index >= 0 && index < daftarResep.size()) {
            daftarResep.set(index, resepBaru);
        }
    }

    public void hapusResep(int index) {
        if (index >= 0 && index < daftarResep.size()) {
            daftarResep.remove(index);
        }
    }

    public ArrayList<Resep> getDaftarResep() {
        return daftarResep;
    }
}
