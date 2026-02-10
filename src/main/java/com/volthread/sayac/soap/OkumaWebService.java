package com.volthread.sayac.soap;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;


// TODO:JAX-WS SOAP Web Servisi arayüzü.
// TODO:SOAP UI, Postman vb. ile çağrılabilir.
// TODO:Servis parametreleri: tckn (int), okuma (int)
// TODO:WSDL: /ws/okuma?wsdl
@WebService(
        name = "OkumaWebService",
        targetNamespace = "http://soap.volthread.sayac.com/"
)
public interface OkumaWebService {

    @WebMethod(operationName = "okumaKaydet")
    @WebResult(name = "sonuc")
    String okumaKaydet(
            @WebParam(name = "tckn") long tckn,
            @WebParam(name = "okuma") int okuma
    );
}
