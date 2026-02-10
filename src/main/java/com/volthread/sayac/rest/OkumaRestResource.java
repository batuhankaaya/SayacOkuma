package com.volthread.sayac.rest;

import com.volthread.sayac.model.OkumaKayitRequest;
import com.volthread.sayac.service.OkumaService;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;


// TODO:JAX-RS REST API - Sayaç okuma kaydı ekleme.
// TODO:POST /api/okuma/kaydet - JSON body: {"tckn": 12345678901, "okuma": 1500}
// TODO:Postman, curl vb. ile çağrılabilir.

@Path("/okuma")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OkumaRestResource {

    private final OkumaService okumaService = new OkumaService();


    @POST
    @Path("/kaydet")
    public Response kaydet(OkumaKayitRequest request) {
        try {
            if (request == null || request.getTckn() <= 0) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"hata\":\"Geçerli TCKN gerekli\"}")
                        .build();
            }
            okumaService.kaydet(request.getTckn(), request.getOkuma());
            return Response.status(Response.Status.CREATED)
                    .entity("{\"mesaj\":\"Kayıt başarıyla oluşturuldu\"}")
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"hata\":\"" + e.getMessage() + "\"}")
                    .build();
        }
    }

}
