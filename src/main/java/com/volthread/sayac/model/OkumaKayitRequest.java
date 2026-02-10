package com.volthread.sayac.model;


// TODO:REST ve SOAP servislerine gelen kayıt isteği için DTO sınıfı.
// TODO:Servis parametreleri: tckn (int) ve okuma (int)
// TODO:JSON deserialization için kullanılır (REST API).

public class OkumaKayitRequest {

    private long tckn;

    private int okuma;


    public OkumaKayitRequest() {
    }

    public OkumaKayitRequest(long tckn, int okuma) {
        this.tckn = tckn;
        this.okuma = okuma;
    }

    public long getTckn() {
        return tckn;
    }

    public void setTckn(long tckn) {
        this.tckn = tckn;
    }

    public int getOkuma() {
        return okuma;
    }

    public void setOkuma(int okuma) {
        this.okuma = okuma;
    }
}
