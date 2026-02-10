package com.volthread.sayac.rest;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

import java.util.HashSet;
import java.util.Set;


// TODO:JAX-RS uygulama konfigürasyonu.
// TODO:Tüm REST endpoint'leri /api altında erişilebilir.
// TODO:: /api/okuma/kaydet

@ApplicationPath("/api")
public class JaxRsApplication extends Application {
    @Override
    public Set<Class<?>> getClasses() {
        Set<Class<?>> classes = new HashSet<>();
        classes.add(OkumaRestResource.class);
        return classes;
    }
}
