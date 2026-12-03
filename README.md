# VeysHub — Freelancer & Project Management

Freelancer ve küçük işletmelerin müşteri şirketlerini, projelerini, görevlerini ve finansal özetlerini tek panelde takip etmesi için geliştirdiğim full-stack proje.

Java/Spring Boot REST API ile React/TypeScript arayüzü ayrı katmanlarda çalışır. Bu depo kişisel portföy projesidir; kurumsal üretim kullanımı veya herkese açık canlı servis iddiası içermez. Ekran görüntüleri aşağıdadır.

## 🚀 Özellikler

- **Dashboard**: Finansal özet, proje yoğunluğu, yaklaşan görevler
- **Şirket Yönetimi**: Müşteri şirketlerini ekleme ve yönetme
- **Proje Takibi**: Proje oluşturma, maliyet takibi, PDF teklif dosyaları
- **Kanban Panosu**: Görev yönetimi, şirket bazlı organizasyon
- **Finansal Takip**: Toplam maliyet, gelir, net kâr hesaplamaları

## 🛠️ Teknolojiler

### Backend
- **Java 21** + **Spring Boot**
- **PostgreSQL** veritabanı
- **JPA/Hibernate** ORM
- **Maven** dependency management

### Frontend
- **React 19** + **TypeScript**
- **Redux Toolkit** state management
- **Tailwind CSS** styling
- **Chart.js** grafikler

## 🏃‍♂️ Hızlı Başlangıç

Gereksinimler: Java 21, Node.js/npm ve PostgreSQL. Komutları klonladığın deponun kökünden çalıştır. Unix sistemlerde Maven wrapper karşılığı `./mvnw` şeklindedir.

### Backend
1. PostgreSQL veritabanı oluştur: `VeysHub`
2. `backend/src/main/resources/application.properties.example` dosyasını aynı dizinde `application.properties` adıyla kopyala
3. Yerel PostgreSQL bağlantı bilgilerini bu dosyaya yaz; gerçek erişim bilgilerini depoya gönderme
4. Çalıştır:
```powershell
cd backend
.\mvnw.cmd spring-boot:run
```
Backend: http://localhost:8080

### Frontend
```bash
cd frontend
npm install
npm start
```
Frontend: http://localhost:3000

## 📊 Dashboard

- **Financial Overview**: Toplam maliyet, gelir, net kâr
- **Project Distribution**: Aylık proje yoğunluğu grafiği
- **Recent Projects**: Son eklenen projeler
- **Upcoming Deadlines**: Yaklaşan görev teslim tarihleri

## 🎯 Kanban Panosu

- Şirket bazlı görev organizasyonu
- 4 durum: TODO, IN_PROGRESS, TESTING, DONE
- Drag & drop görev taşıma
- Görev ekleme, düzenleme, silme

## 💰 Finansal Takip

- **Total Cost**: Toplam proje maliyetleri
- **Total Revenue**: Anlaşılan fiyatlar
- **Net Profit**: Gerçekleşen ödemeler - maliyetler
- **Expected Payment**: Bekleyen ödemeler

## 📁 Proje Yapısı

```
VeysHub/
├── backend/          # Spring Boot API
├── frontend/         # React uygulaması
└── README.md         # Bu dosya
```

## 🔧 Veritabanı

- **companies**: Müşteri şirketleri
- **projects**: Proje bilgileri ve maliyetler
- **tasks**: Görevler ve durumları

## 📝 Notlar

- Tüm finansal hesaplamalar Türk Lirası (₺) cinsinden
- Proje teklif dosyaları PDF formatında saklanır
- Kanban panosu şirket bazlı, iç kısımdaki layout Şirket > Proje bazı çalışır
- Dashboard, API üzerinden alınan verileri gösterir; WebSocket tabanlı canlı yayın iddiası yoktur.

---


## 📸 Screenshots

### Dashboard
![Dashboard](images/Dashboard.png)

### Kanban Board
![Kanban](images/Kanban.png)

### Project Management
![Projects](images/Projects.png)

### Company Management
![Companies](images/Companies.png)

---

**VeysHub** - Freelancer işlerinizi profesyonelce yönetin! 🎯

