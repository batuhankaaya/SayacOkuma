package com.volthread.sayac.model;

import java.time.LocalDateTime;


// TODO:Listeleme sayfası grid alanları için Data Transfer Object.
// TODO: Veritabanından çekilen veriler bu sınıfla JSP'ye taşınır.
// TODO: kolonları: Müşteri Kimlik Numarası, Müşteri Adı Soyadı, Son Okunan Değer, Son Okuma Tarihi

public class OkumaListeDTO {

    private Long musteriKimlikNo;

    private String musteriAdSoyad;

    private Integer sonOkunanDeger;


    private LocalDateTime sonOkumaTarihi;

    public OkumaListeDTO() {
    }

    public OkumaListeDTO(Long musteriKimlikNo, String musteriAdSoyad, Integer sonOkunanDeger, LocalDateTime sonOkumaTarihi) {
        this.musteriKimlikNo = musteriKimlikNo;
        this.musteriAdSoyad = musteriAdSoyad;
        this.sonOkunanDeger = sonOkunanDeger;
        this.sonOkumaTarihi = sonOkumaTarihi;
    }

    public Long getMusteriKimlikNo() {
        return musteriKimlikNo;
    }

    public void setMusteriKimlikNo(Long musteriKimlikNo) {
        this.musteriKimlikNo = musteriKimlikNo;
    }

    public String getMusteriAdSoyad() {
        return musteriAdSoyad;
    }

    public void setMusteriAdSoyad(String musteriAdSoyad) {
        this.musteriAdSoyad = musteriAdSoyad;
    }

    public Integer getSonOkunanDeger() {
        return sonOkunanDeger;
    }

    public void setSonOkunanDeger(Integer sonOkunanDeger) {
        this.sonOkunanDeger = sonOkunanDeger;
    }

    public LocalDateTime getSonOkumaTarihi() {
        return sonOkumaTarihi;
    }

    public void setSonOkumaTarihi(LocalDateTime sonOkumaTarihi) {
        this.sonOkumaTarihi = sonOkumaTarihi;
    }
}
