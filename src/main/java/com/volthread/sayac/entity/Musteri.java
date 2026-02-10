package com.volthread.sayac.entity;

import jakarta.persistence.*;


// TODO:MUSTERI tablosuna karşılık gelen JPA Entity sınıfı.
// TODO:Müşteri bilgilerini (TCKN, ad, soyad) veritabanında tutmak için kullanılır.

@Entity
@Table(name = "MUSTERI")
public class Musteri {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Integer id;

    @Column(name = "TCKN", nullable = false, unique = true)
    private Long tckn;

    @Column(name = "AD", length = 100)
    private String ad;

    @Column(name = "SOYAD", length = 100)
    private String soyad;
    public Musteri() {
    }

    public Musteri(Long tckn) {
        this.tckn = tckn;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Long getTckn() {
        return tckn;
    }

    public void setTckn(Long tckn) {
        this.tckn = tckn;
    }

    public String getAd() {
        return ad;
    }

    public void setAd(String ad) {
        this.ad = ad;
    }

    public String getSoyad() {
        return soyad;
    }

    public void setSoyad(String soyad) {
        this.soyad = soyad;
    }

// TODO:Ad ve soyadı birleştirir. Boşsa TCKN döner.
// TODO:Listeleme sayfasında "Müşteri Adı Soyadı" kolonunda gösterilir.
    public String getAdSoyad() {
        if ((ad == null || ad.isBlank()) && (soyad == null || soyad.isBlank())) {
            return String.valueOf(tckn);
        }
        return (ad != null ? ad : "") + " " + (soyad != null ? soyad : "").trim();
    }
}
