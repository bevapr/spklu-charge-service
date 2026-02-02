# Chargedeck Backend Service

Backend service untuk mengelola data SPKLU, Chargebox, Connector, dan Distributor Chargebox.  
Project ini dibuat sebagai bagian dari technical test dengan fokus pada desain entity, relasi database, dan implementasi REST API menggunakan Spring Boot.

---

## Tech Stack
- Java 21  
- Spring Boot  
- Spring Data JPA (Hibernate)  
- PostgreSQL  
- Maven  
- Postman (API Testing)  
- DBeaver (Database Management)

---

##  Running Application

1. Konfigurasi database di `application.properties`  
2. Jalankan aplikasi:

```bash
mvn clean spring-boot:run
```

Aplikasi akan berjalan di:
```
http://localhost:8080
```

---

## API Documentation (Postman)

Semua endpoint dapat diakses dan diuji melalui Postman Collection berikut:
```
https://saturn-5191.postman.co/workspace/My-Workspace~a930efb4-56dd-4994-8299-a47a88d8eef0/collection/34728567-0e3b7508-8bea-44b7-a60d-85864c6c8866?action=share&creator=34728567
```
---

## Notes

- ERD digunakan sebagai referensi awal, implementasi entity disesuaikan dengan asumsi kebutuhan sistem.  
- Relasi entity dibuat eksplisit menggunakan foreign key untuk menjaga fleksibilitas dan performa.  
- DTO digunakan untuk memisahkan entity dengan response API.
