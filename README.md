# VeysHub - Freelancer Management Panel

Modern ve kullanışlı bir freelancer yönetim paneli. Şirketler, projeler, görevler ve Kanban panosu ile tam entegre çalışma ortamı.
Ekran görüntüleri yazının sonundadır.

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
- **React 18** + **TypeScript**
- **Redux Toolkit** state management
- **Tailwind CSS** styling
- **Chart.js** grafikler

## 🏃‍♂️ Hızlı Başlangıç

### Backend
1. PostgreSQL veritabanı oluştur: `VeysHub`
2. `application.properties.example`'ı kopyala → `application.properties`
3. Veritabanı şifreni `application.properties`'e yaz
4. Çalıştır:
```bash
cd backend
./mvnw.cmd spring-boot:run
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
- Dashboard verileri gerçek zamanlı güncellenir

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
