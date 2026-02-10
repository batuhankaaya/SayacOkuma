package com.volthread.sayac.service;

import com.volthread.sayac.entity.Musteri;
import com.volthread.sayac.entity.Okuma;
import com.volthread.sayac.model.OkumaListeDTO;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;

import com.volthread.sayac.util.JpaUtil;

import java.util.ArrayList;
import java.util.List;


// TODO:Sayaç okuma iş mantığını yöneten servis sınıfı.
// TODO:REST ve SOAP servisleri tarafından ortak kullanılır.
// TODO:Veritabanına kayıt ekleme ve listeleme işlemlerini yapar.

public class OkumaService {


    public void kaydet(long tckn, int okuma) {
        EntityManager em = JpaUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();

            Musteri musteri = findMusteriByTckn(em, tckn);
            if (musteri == null) {
                musteri = new Musteri(tckn);
                em.persist(musteri);
            }

            Okuma okumaEntity = new Okuma(tckn, okuma);
            em.persist(okumaEntity);

            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw new RuntimeException("Kayıt sırasında hata oluştu: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

   
    public List<OkumaListeDTO> tumKayitlariListele() {
        EntityManager em = JpaUtil.getEntityManagerFactory().createEntityManager();
        try {
            TypedQuery<Object[]> query = em.createQuery(
                    "SELECT o.tckn, m.ad, m.soyad, o.okmDeg, o.okmTrh " +
                    "FROM Okuma o " +
                    "LEFT JOIN Musteri m ON m.tckn = o.tckn " +
                    "ORDER BY o.okmTrh DESC",
                    Object[].class
            );

            List<Object[]> results = query.getResultList();
            List<OkumaListeDTO> liste = new ArrayList<>();

            for (Object[] row : results) {
                Long tckn = (Long) row[0];
                String ad = row[1] != null ? (String) row[1] : "";
                String soyad = row[2] != null ? (String) row[2] : "";
                String adSoyad = (ad + " " + soyad).trim();
                if (adSoyad.isEmpty()) {
                    adSoyad = String.valueOf(tckn);
                }

                liste.add(new OkumaListeDTO(
                        tckn,
                        adSoyad,
                        (Integer) row[3],
                        (java.time.LocalDateTime) row[4]
                ));
            }
            return liste;
        } finally {
            em.close();
        }
    }

    private Musteri findMusteriByTckn(EntityManager em, long tckn) {
        try {
            TypedQuery<Musteri> query = em.createQuery(
                    "SELECT m FROM Musteri m WHERE m.tckn = :tckn",
                    Musteri.class
            );
            query.setParameter("tckn", tckn);
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}
