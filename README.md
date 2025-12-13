# Selenium WebDriver Test Projesi

Bu proje, Selenium WebDriver ve TestNG kullanılarak hazırlanmış bir UI test otomasyon çalışmasıdır.  
Amaç, temel test senaryolarını Page Object Model (POM) yapısına uygun şekilde uygulamaktır.

## Kullanılan Teknolojiler
- Java
- Selenium WebDriver
- TestNG
- Maven

## Proje Yapısı
- BaseTest: Test öncesi ve sonrası tarayıcı işlemlerini yönetir
- BasePage: Sayfa sınıflarında ortak kullanılan Selenium metotlarını içerir
- Page sınıfları: Sayfaya özel işlemleri barındırır
- Test sınıfları: Test senaryolarını çalıştırır
- Enum yapısı: Form alanlarını sabit ve kontrollü şekilde kullanmak için tercih edilmiştir

## Test Senaryoları

### Add / Edit Record testi
- Web Tables sayfası açılır
- Yeni bir kayıt eklenir
- Eklenen kayıt düzenlenir
- Güncellemenin başarılı olduğu kontrol edilir

### Click Button testi
- Elements menüsünden Buttons sayfası açılır
- "Click Me" butonuna tıklanır
- Ekranda çıkan mesaj doğrulanır

Her senaryo:
- CSS Selector kullanılarak
- XPath kullanılarak  
  ayrı ayrı test edilmiştir.

## Test Çalıştırma
Testler TestNG kullanılarak çalıştırılır.  
Aynı senaryonun CSS ve XPath testleri paralel, farklı senaryolar ise sıralı şekilde çalışmaktadır.

## Not
Bu proje eğitim ve ödev amaçlı hazırlanmıştır.
