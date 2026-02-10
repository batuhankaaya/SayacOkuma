
// TODO:Sayaç Okuma Web Uygulaması - Veritabanı DDL Script
// TODO:Veritabanı: MySQL
// TODO:Kullanım: mysql -u root -p < database/ddl-schema.sql

// TODO:Veritabanı oluştur - UTF-8 karakter seti ile Türkçe karakter desteği
CREATE DATABASE IF NOT EXISTS sayac_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE sayac_db;

// TODO: Veritabanı kullanıcısı (isteğe bağlı - production'da farklı kullanıcı/şifre kullanın)
CREATE USER IF NOT EXISTS 'sayac_user'@'localhost' IDENTIFIED BY 'sayac_pass';
GRANT ALL PRIVILEGES ON sayac_db.* TO 'sayac_user'@'localhost';
FLUSH PRIVILEGES;

// TODO:MUSTERI Tablosu: Müşteri bilgilerini tutar
// TODO:ID: Otomatik artan primary key
// TODO:TCKN: Kimlik numarası, benzersiz
// TODO:AD, SOYAD: Opsiyonel alanlar (servis sadece TCKN alır)
CREATE TABLE IF NOT EXISTS MUSTERI (
    ID INT NOT NULL AUTO_INCREMENT,
    TCKN BIGINT NOT NULL,
    AD VARCHAR(100) DEFAULT NULL,
    SOYAD VARCHAR(100) DEFAULT NULL,
    PRIMARY KEY (ID),
    UNIQUE KEY UK_MUSTERI_TCKN (TCKN)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

// TODO:OKUMA Tablosu: Sayaç okuma kayıtlarını tutar
// TODO:: Otomatik artan primary key
// TODO:TCKN: Hangi müşterinin okuması
// TODO:OKM_DEG: Okunan değer (okuma parametresi)
// TODO:OKM_TRH: Okuma tarihi, otomatik atanır
CREATE TABLE IF NOT EXISTS OKUMA (
    ID INT NOT NULL AUTO_INCREMENT,
    TCKN BIGINT NOT NULL,
    OKM_DEG INT NOT NULL,
    OKM_TRH TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (ID),
    KEY IDX_OKUMA_TCKN (TCKN),
    KEY IDX_OKUMA_TRH (OKM_TRH)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
