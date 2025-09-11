
[Go to English Version](#car-rental-microservices-project)

# Araba Kiralama Mikroservis Projesi
Araba Kiralama Mikroservis Projesi, araçları kiralayan kullanıcıların bilgilerini takip etmek ve yönetmek amacıyla geliştirilmiş bir Spring Boot mikroservis uygulamasıdır.

## Mikroservisler
 - Car Service: Araç bilgilerini yönetir (marka, model, fiyat, stok durumu vb.).

 - Customer Service: Müşteri bilgilerini yönetir (isim, iletişim, kullanıcı bilgileri vb.).

 - Rent Service: Kiralanan araçların bilgilerini yönetir (hangi müşteri hangi aracı kiraladı, tarih vb.).

 - API Gateway: Tüm mikroservislerin tek noktadan yönetimi ve yönlendirilmesi.

## Özellikler

 - Araç, müşteri ve kiralama bilgilerini yönetme

 - DTO kullanımı ile veri transferi

 - Spring Data JPA ile repository sorguları (custom @Query ve JPA keywords)

 - Global exception handling ile güvenli hata yönetimi

 - API Gateway üzerinden servis yönlendirme

 - Maven ile bağımlılık yönetimi ve build

-  Servisler arası  OpenFeign ile senkron iletişim


## Kullanılan Teknolojiler

 - Java 17

 - Spring Boot

 - Maven

 - PostgreSQL (lokal)

 - Resilience4j

 - OpenFeign

 - Swagger

 - Api Gateway


## Kurulum

Projeyi klonlayın:

```bash
git clone <https://github.com/KemalKeskin/car-rent-microservices.git>
cd car-rent-microservices
```

Maven ile mikroservisleri çalıştırın:

Her servis için ayrı terminalde:
```bash
cd car-service
mvn clean install
mvn spring-boot:run

```
```bash
cd customer-service
mvn clean install
mvn spring-boot:run

```
```bash
cd rent-service
mvn clean install
mvn spring-boot:run

```
```bash
cd api-gateway
mvn clean install
mvn spring-boot:run

```

## API Endpointleri

Tüm endpointler /api/ ile başlar:

 - Car Service: http://localhost:8081/api/cars</br>

 - Customer Service: http://localhost:8082/api/customers</br>

 - Rent Service: http://localhost:8083/api/rents</br>

 - API Gateway: http://localhost:8080/api
(tüm servisler buradan yönlendirilir)


## Ek Bilgiler

Servislerin Veri tabanı / port  Ayarları:

Car Service
```bash
spring.jpa.properties.hibernate.dialect = org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=update 
spring.jpa.hibernate.show-sql=true
spring.datasource.url=jdbc:postgresql://localhost:5432/car
spring.datasource.username=postgres 
spring.datasource.password=****** (kendi şifrenizi giriniz)
spring.jpa.properties.javax.persistence.validation.mode = none

server.port=8081

```

Customer Service
```bash
spring.jpa.properties.hibernate.dialect = org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=update 
spring.jpa.hibernate.show-sql=true
spring.datasource.url=jdbc:postgresql://localhost:5432/customer
spring.datasource.username=postgres 
spring.datasource.password=****** (kendi şifrenizi giriniz)
spring.jpa.properties.javax.persistence.validation.mode = none

server.port=8082
```

Rent  Service
```bash
spring.jpa.properties.hibernate.dialect = org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=update 
spring.jpa.hibernate.show-sql=true
spring.datasource.url=jdbc:postgresql://localhost:5432/rent
spring.datasource.username=postgres 
spring.datasource.password=******  (kendi şifrenizi giriniz)
spring.jpa.properties.javax.persistence.validation.mode = none

server.port=8084

```

Api Gateway
```bash

server.port=8080

```

##
Her servise Swagger arayüzüne erişim URL'si ve swagger/OpenAPI JSON dokümanının URL’si için şu kodu ekleyiniz: 
```bash
springdoc.swagger-ui.path=/swagger-ui/index.html
springdoc.api-docs.path=/api-docs

```
## 
Api Gateway Servisine resilience4j  / actuator ayarları için 
```bash
resilience4j.circuitbreaker.configs.default.registerHealthIndicator=true

resilience4j.circuitbreaker.configs.default.slidingWindowType=COUNT_BASED

resilience4j.circuitbreaker.config.default.slidingWindowSize=10

resilience4j.circuitbreaker.configs.default.failureRateThreshold=50

resilience4j.circuitbreaker.configs.default.waitDurationInOpenState=5s

resilience4j.circuitbreaker.configs.default.permittedNumberOfCallsInHalfOpenState=5

resilience4j.circuitbreaker.configs.default.automaticTransitionFromOpenToHalfOpenEnabled=true

resilience4j.timelimiter.configs.default.timeout-duration=3s


# Actuator endpoints

management.endpoints.web.exposure.include=*

management.health.circuitbreaker.enabled=true

management.endpoints.health.show-details=always

```


## APİ Gateway den diğer servislere açılır liste ile erişmek için 
```bash
springdoc.swagger-ui.urls[0].name=Car Service
springdoc.swagger-ui.urls[0].url=http://localhost:8081/v3/api-docs
springdoc.swagger-ui.urls[1].name=customer Service
springdoc.swagger-ui.urls[1].url=http://localhost:8082/v3/api-docs
springdoc.swagger-ui.urls[2].name=rent Service

```





## Car Rental Microservices Project
The Car Rental Microservices Project is a Spring Boot microservices application developed to manage and track information of users who rent cars.


## Microservices

- Car Service: Manages car information (brand, model, price, stock status, etc.).

- Customer Service: Manages customer information (name, contact details, user account, etc.).

- Rent Service: Manages rented car information (which customer rented which car, rental dates, etc.).

- API Gateway: Centralized management and routing for all microservices.

## Features

- Manage cars, customers, and rental information

- Data transfer using DTOs

- Repository queries with Spring Data JPA (custom @Query and JPA keywords)

- Secure error handling with global exception management

- Service routing through API Gateway

- Dependency management and build with Maven

- Synchronous communication between services using OpenFeign


##Technologies

 - Java 17

 - Spring Boot

 - Maven

 - PostgreSQL (lokal)

 - Resilience4j

 - OpenFeign

 - Swagger

 - Api Gateway


## Setup

Clone the project:

```bash
git clone <https://github.com/KemalKeskin/car-rent-microservices.git>
cd car-rent-microservices
```

Run the microservices with Maven:

In a separate terminal for each service:
```bash
cd car-service
mvn clean install
mvn spring-boot:run

```
```bash
cd customer-service
mvn clean install
mvn spring-boot:run

```
```bash
cd rent-service
mvn clean install
mvn spring-boot:run

```
```bash
cd api-gateway
mvn clean install
mvn spring-boot:run

```

## API Endpoints

All endpoints start with /api/:

 - Car Service: http://localhost:8081/api/cars</br>

 - Customer Service: http://localhost:8082/api/customers</br>

 - Rent Service: http://localhost:8083/api/rents</br>

 - API Gateway: http://localhost:8080/api
(all services are routed through here)


## Additional Information

Database / Port Settings for the Services:

Car Service
```bash
spring.jpa.properties.hibernate.dialect = org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=update 
spring.jpa.hibernate.show-sql=true
spring.datasource.url=jdbc:postgresql://localhost:5432/car
spring.datasource.username=postgres 
spring.datasource.password=****** (Enter your own password)
spring.jpa.properties.javax.persistence.validation.mode = none

server.port=8081

```

Customer Service
```bash
spring.jpa.properties.hibernate.dialect = org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=update 
spring.jpa.hibernate.show-sql=true
spring.datasource.url=jdbc:postgresql://localhost:5432/customer
spring.datasource.username=postgres 
spring.datasource.password=****** (Enter your own password)
spring.jpa.properties.javax.persistence.validation.mode = none

server.port=8082
```

Rent  Service
```bash
spring.jpa.properties.hibernate.dialect = org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=update 
spring.jpa.hibernate.show-sql=true
spring.datasource.url=jdbc:postgresql://localhost:5432/rent
spring.datasource.username=postgres 
spring.datasource.password=******  (Enter your own password)
spring.jpa.properties.javax.persistence.validation.mode = none

server.port=8084

```

Api Gateway
```bash

server.port=8080

```

##
Add the following code to each service for accessing the Swagger UI URL and the Swagger/OpenAPI JSON document URL:
```bash
springdoc.swagger-ui.path=/swagger-ui/index.html
springdoc.api-docs.path=/api-docs

```
## 
For the API Gateway service, settings for Resilience4j / Actuator:
```bash
resilience4j.circuitbreaker.configs.default.registerHealthIndicator=true

resilience4j.circuitbreaker.configs.default.slidingWindowType=COUNT_BASED

resilience4j.circuitbreaker.config.default.slidingWindowSize=10

resilience4j.circuitbreaker.configs.default.failureRateThreshold=50

resilience4j.circuitbreaker.configs.default.waitDurationInOpenState=5s

resilience4j.circuitbreaker.configs.default.permittedNumberOfCallsInHalfOpenState=5

resilience4j.circuitbreaker.configs.default.automaticTransitionFromOpenToHalfOpenEnabled=true

resilience4j.timelimiter.configs.default.timeout-duration=3s


# Actuator endpoints

management.endpoints.web.exposure.include=*

management.health.circuitbreaker.enabled=true

management.endpoints.health.show-details=always

```


## To access other services from the API Gateway via a dropdown/list:
```bash
springdoc.swagger-ui.urls[0].name=Car Service
springdoc.swagger-ui.urls[0].url=http://localhost:8081/v3/api-docs
springdoc.swagger-ui.urls[1].name=customer Service
springdoc.swagger-ui.urls[1].url=http://localhost:8082/v3/api-docs
springdoc.swagger-ui.urls[2].name=rent Service

```












