# Sayaç Web Uygulaması – Çalıştırma Rehberi

Bu dokümanda uygulamayı ilk kurulumdan başlayarak nasıl çalıştırabileceğinizi basit şekilde anlatmaya çalıştım. Aşağıdaki adımları takip ederek projeyi kolayca ayağa kaldırabilirsiniz.

---

## Ön Koşullar

Projeyi çalıştırmadan önce sisteminizde şunların kurulu olması gerekiyor:

- Java 11 veya üzeri  
- Maven  
- MySQL (çalışır durumda olmalı)

Eğer kurulu değilse Mac kullanıyorsanız şu komutlarla kurabilirsiniz:

```bash
brew install maven mysql
brew services start mysql

1. Veritabanını Oluşturma
mysql -u root -e "
CREATE DATABASE IF NOT EXISTS sayac_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE sayac_db;
CREATE TABLE IF NOT EXISTS MUSTERI (
    ID INT NOT NULL AUTO_INCREMENT,
    TCKN BIGINT NOT NULL,
    AD VARCHAR(100) DEFAULT NULL,
    SOYAD VARCHAR(100) DEFAULT NULL,
    PRIMARY KEY (ID),
    UNIQUE KEY UK_MUSTERI_TCKN (TCKN)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
CREATE TABLE IF NOT EXISTS OKUMA (
    ID INT NOT NULL AUTO_INCREMENT,
    TCKN BIGINT NOT NULL,
    OKM_DEG INT NOT NULL,
    OKM_TRH TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (ID),
    KEY IDX_OKUMA_TCKN (TCKN),
    KEY IDX_OKUMA_TRH (OKM_TRH)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
CREATE USER IF NOT EXISTS 'sayac_user'@'localhost' IDENTIFIED BY 'sayac_pass';
GRANT ALL PRIVILEGES ON sayac_db.* TO 'sayac_user'@'localhost';
FLUSH PRIVILEGES;
"

brew services start mysql
mvn clean package cargo:run
