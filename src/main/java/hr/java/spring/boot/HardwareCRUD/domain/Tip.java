package hr.java.spring.boot.HardwareCRUD.domain;

public enum Tip {
    CPU("Procesor"), GPU("Graficka kartica"), MBO("Maticna ploca"), RAM("Radna memorija"), STORAGE("Pohrana podataka"), OTHER("Ostalo");

    private final String naziv;

    Tip(String naziv) {
        this.naziv = naziv;
    }

    public String getNaziv() {
        return naziv;
    }

    public static Tip getTip(String naziv) {
        for (Tip value : Tip.values()) {
            if (naziv.equalsIgnoreCase(value.getNaziv())) return value;
        }
        return Tip.OTHER;
    }
}
