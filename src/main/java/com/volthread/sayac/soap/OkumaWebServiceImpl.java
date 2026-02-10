package com.volthread.sayac.soap;

import com.volthread.sayac.service.OkumaService;

import jakarta.jws.WebService;

@WebService(
        endpointInterface = "com.volthread.sayac.soap.OkumaWebService",
        serviceName = "OkumaWebService",
        targetNamespace = "http://soap.volthread.sayac.com/"
)
public class OkumaWebServiceImpl implements OkumaWebService {

    private final OkumaService okumaService = new OkumaService();

    @Override
    public String okumaKaydet(long tckn, int okuma) {
        try {
            if (tckn <= 0) {
                return "HATA: Geçerli TCKN gerekli";
            }
            okumaService.kaydet(tckn, okuma);
            return "Kayıt başarıyla oluşturuldu";
        } catch (Exception e) {
            return "HATA: " + e.getMessage();
        }
    }
}
