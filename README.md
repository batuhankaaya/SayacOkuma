# Sayaç Okuma Web Uygulaması

Bu projede müşterilerin sayaç okuma bilgilerini kaydedebileceğimiz ve listeleyebileceğimiz basit bir Java / Jakarta EE web uygulaması geliştirdim. Uygulama hem REST API hem SOAP web servisi hem de JSP tabanlı web arayüzü içeriyor. Tüm proje tek bir WAR dosyası olarak paketleniyor ve Tomcat üzerinde çalışıyor. Veriler MySQL veritabanında tutuluyor, herhangi bir in-memory çözüm kullanılmıyor. Bu projeyi geliştirirken amacım REST ve SOAP servislerini birlikte kullanmak, veritabanı bağlantısını yönetmek ve basit bir web arayüzü üzerinden kayıtları gösterebilen katmanlı bir yapı kurmaktı.

## Gereksinimler

Projeyi çalıştırmak için aşağıdakiler yeterlidir:

- Java 11 veya üzeri  
- Maven 3.6 veya üzeri  
- MySQL 8 (isteğe bağlı Oracle DB de kullanılabilir)

## Kurulum

Öncelikle veritabanını oluşturman gerekiyor. MySQL kullanıyorsan terminalden şu komutu çalıştırabilirsin:

```bash
mysql -u root -p < database/ddl-schema.sql
src/main/resources/META-INF/persistence.xml

Derleme ve WAR Oluşturma
mvn clean package

Uygulamayı Çalıştırma
mvn clean package cargo:run
http://localhost:8080/sayac-webapp/
