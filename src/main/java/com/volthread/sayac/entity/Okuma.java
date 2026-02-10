package com.volthread.sayac.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;


// TODO:OKUMA tablosuna karşılık gelen JPA Entity sınıfı.
// TODO: Müşteri sayaç okuma bilgilerini (TCKN, okunan değer, okuma tarihi) tutar.

@Entity
@Table(name = "OKUMA")
public class Okuma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Integer id;

    @Column(name = "TCKN", nullable = false)
    private Long tckn;

    @Column(name = "OKM_DEG", nullable = false)
    private Integer okmDeg;

    @Column(name = "OKM_TRH", nullable = false)
    private java.time.LocalDateTime okmTrh;

    public Okuma() {
    }

    public Okuma(Long tckn, Integer okmDeg) {
        this.tckn = tckn;
        this.okmDeg = okmDeg;
        this.okmTrh = LocalDateTime.now();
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

    public Integer getOkmDeg() {
        return okmDeg;
    }

    public void setOkmDeg(Integer okmDeg) {
        this.okmDeg = okmDeg;
    }

    public LocalDateTime getOkmTrh() {
        return okmTrh;
    }

    public void setOkmTrh(LocalDateTime okmTrh) {
        this.okmTrh = okmTrh;
    }
}
