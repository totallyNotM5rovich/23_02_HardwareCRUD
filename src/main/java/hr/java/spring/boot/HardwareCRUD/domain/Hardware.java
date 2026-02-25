package hr.java.spring.boot.HardwareCRUD.domain;


import hr.java.spring.boot.HardwareCRUD.dto.HardwareRequestDTO;

import java.math.BigDecimal;
import java.util.UUID;


public class Hardware {
    private String naziv;
    private String sifra;
    private Tip tip;
    private BigDecimal cijena;
    private int kolicina;

    public Hardware() {
    }

    public Hardware(String naziv, String sifra, Tip tip, BigDecimal cijena, int kolicina) {
        this.naziv = naziv;
        this.sifra = sifra;
        this.tip = tip;
        this.cijena = cijena;
        this.kolicina = kolicina;
    }

    public Hardware(String naziv, Tip tip, BigDecimal cijena, int kolicina) {
        this.naziv = naziv;
        this.tip = tip;
        this.cijena = cijena;
        this.kolicina = kolicina;
        this.sifra = UUID.randomUUID().toString();
    }

    public Hardware(HardwareRequestDTO hardwareRequest) {
        this.naziv = hardwareRequest.getNaziv();
        this.tip = Tip.getTip(hardwareRequest.getTip());
        this.cijena = hardwareRequest.getCijena();
        this.sifra = UUID.randomUUID().toString();
        this.kolicina = 0;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public int getKolicina() {
        return kolicina;
    }

    public void setKolicina(int kolicina) {
        this.kolicina = kolicina;
    }

    public BigDecimal getCijena() {
        return cijena;
    }

    public void setCijena(BigDecimal cijena) {
        this.cijena = cijena;
    }

    public Tip getTip() {
        return tip;
    }

    public void setTip(Tip tip) {
        this.tip = tip;
    }

    public String getSifra() {
        return sifra;
    }

    public void setSifra(String sifra) {
        this.sifra = sifra;
    }
}
