# Production Planning Engine (PPE) ⚙️

یک سیستم هوشمند برای شبیه‌سازی موجودی انبار و برنامه‌ریزی خودکار تولید (Production Scheduling) بر اساس تحلیل داده‌های اکسل.

[!Java](https://img.shields.io/badge/Java-21-orange.svg)
[!Spring Boot](https://img.shields.io/badge/Spring Boot-3.3.0-green.svg)
[!Docker](https://img.shields.io/badge/Docker-Ready-blue.svg)
[!Maven](https://img.shields.io/badge/Maven-Build-purple.svg)

## 📝 معرفی پروژه
در محیط‌های صنعتی، برنامه‌ریزی دستی برای خطوط تولید پرهزینه و خطاپذیر است. این پروژه یک موتور محاسباتی است که با دریافت داده‌های خام تولید (موجودی، ظرفیت و نرخ تولید) از فایل اکسل، یک شبیه‌سازی ساعت‌به‌ساعت انجام داده و برنامه بهینه برای تغذیه خط تولید را استخراج می‌کند.

### ویژگی‌های کلیدی:
- Simulation Engine: شبیه‌سازی دقیق کاهش موجودی انبار در طول شیفت کاری.
- Smart Excel Mapping: الگوریتم مقاوم در برابر تغییرات ظاهری فایل اکسل (عدم حساسیت به بزرگی/کوچکی حروف یا فضاهای خالی در هدرها).
- Clean Architecture: پیاده‌سازی بر اساس اصول تفکیک مسئولیت‌ها (Separation of Concerns).
- Dockerized: آماده استقرار در محیط‌های کانتینری با استفاده از Multi-stage build.

---

## 🛠️ تکنولوژی‌های مورد استفاده
- Backend: Java 21 (LTS) & Spring Boot 3.3
- Data Processing: Apache POI (برای کار با اکسل)
- Containerization: Docker & Docker Compose
- Testing: JUnit 5, Mockito, AssertJ (تست‌های واحد و یکپارچگی)
- API Documentation: Swagger / OpenAPI

---

## 🏗️ ساختار پروژه (Project Structure)

├── src/main/java/com/hosseini/production_planning_engine/
│   ├── application/     # لایه سرویس اپلیکیشن (PlanningApplicationService)
│   ├── domain/          # منطق اصلی (Model, Service, Policy, Calculator)
│   ├── infrastructure/  # پیاده‌سازی اکسل (Reader, Writer, Interfaces)
│   ├── exception/       # مدیریت خطاهای اختصاصی
│   └── web/             # کنترلرهای REST

---

## 🚀 نحوه اجرا و استفاده

### روش اول: استفاده از Docker (پیشنهادی)
بدون نیاز به نصب هیچ ابزاری، فقط با داشتن Docker:
docker-compose up --build
برنامه در پورت `8080` آماده به کار خواهد بود.

### روش دوم: استفاده از Maven
mvn clean package
java -jar target/production_planning_engine-0.0.1-SNAPSHOT.jar

---

## 📊 منطق محاسباتی (Core Logic)
سیستم از الگوریتم زیر برای شبیه‌سازی استفاده می‌کند:
1. بررسی وضعیت:* در هر ساعت، اگر `Inventory < Line Capacity` باشد، یک سیگنال تولید صادر می‌شود.

2. *محاسبه مقدار: مقدار تولید بر اساس کسریِ ظرفیت و ضریب بسته‌بندی (`Packing Factor`) محاسبه می‌گردد.
3. زمان‌بندی: زمان دقیق "Feeding Time" با در نظر گرفتن آفست شروع شیفت (07:00 صبح) تعیین می‌شود.

---

## 🗺️ نقشه راه توسعه (Roadmap / TODOs)
من برای آینده این پروژه، مسیرهای زیر را در نظر دارم:

Multi-shift Support: اضافه کردن منطق محاسباتی برای شیفت‌های شب و عصر.

Advanced Validation: پیاده‌سازی اعتبارسنجی دقیق داده‌های اکسل پیش از پردازش (Data Integrity).

Legacy Support: پشتیبانی از فرمت‌های قدیمی `.xls`.

UI Dashboard: طراحی یک پنل کاربری برای مشاهده نمودارهای پیش‌بینی موجودی.

### نمونه ورودی و خروجی
![ورودی اکسل](docs/input_sample.png)
*تصویر بالا: نمونه داده‌های ورودی قطعات*

![خروجی سیستم](docs/output_sample.png)
*تصویر بالا: برنامه تولید محاسبه شده توسط سیستم*

---

## 👨‍💻 نویسنده
زهرا حسینی فر 
توسعه‌دهنده جاوا و علاقه‌مند به حل چالش‌های صنعتی با استفاده از نرم‌افزار.