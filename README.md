# CSSselectorTest

Bu proje, Selenium WebDriver ve TestNG kullanılarak geliştirilmiş bir UI test projesidir.  
Projenin amacı, Page Object Model (POM) yapısını kullanarak temel otomasyon test senaryolarını uygulamaktır.

## Kullanılan Teknolojiler
- Java
- Selenium WebDriver
- TestNG
- Maven

## Proje Yapısı
- base: Test öncesi ve sonrası işlemleri yöneten sınıflar
- pages: Sayfa bazlı işlemleri içeren Page Object sınıfları
- enums: Form alanlarını temsil eden enum yapısı
- tests: Test senaryolarının bulunduğu sınıflar

## Test Senaryoları

### Kayıt Ekleme ve Güncelleme
- Web Tables sayfası açılır
- Yeni bir kayıt eklenir
- Eklenen kayıt düzenlenir
- Güncellemenin başarılı olduğu kontrol edilir

### Button Click Testi
- Elements menüsünden Buttons sayfası açılır
- "Click Me" butonuna tıklanır
- Ekranda çıkan mesaj doğrulanır

## Notlar
- Projede Page Object Model yapısı kullanılmıştır
- Ortak Selenium işlemleri BasePage sınıfında toplanmıştır
- Testler TestNG ile çalıştırılmaktadır
- Proje eğitim amaçlı hazırlanmıştır
