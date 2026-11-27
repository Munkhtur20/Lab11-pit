# Лаб 11 — Mutation testing (PIT)

**Овог нэр:** Овог Нэр  
**Оюутны код:** Оюутны код

```
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment Temurin-17.0.21.1+2 (build 17.0.21.1+2)
OpenJDK 64-Bit Server VM Temurin-17.0.21.1+2 (build 17.0.21.1+2, mixed mode, sharing)
Apache Maven 3.9.6 (bc0240f3c744dd6b6ec2920b3cd08dcc295161ae)
Maven home: /Users/imac/apache-maven-3.9.6
Java version: 17.0.21.1, vendor: Eclipse Adoptium, runtime: /Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home
```

## Эхний хэмжилт (Starter)

- JaCoCo: Line 25/25, Branch 38/41 (`results/jacoco-start.csv`, зураг: `images/jacoco-start.png`)
- PIT: `>> Generated 63 mutations Killed 17 (27%)` (`results/pit-start.txt`)

![JaCoCo](images/jacoco-start.png)

**Ажиглалт:** Line coverage 25/25 буюу "төгс" харагдаж байгаа ч PIT 63 мутантаас ердөө 17-ийг (27%) барьсан. Хамралт нь тестийн ажиллуулсан мөрийг л хэмждэг, харин mutation score нь тест ТОДОРХОЙ ЗАН ТӨЛӨВИЙН өөрчлөлтийг ИЛРҮҮЛЖ чадаж байгааг хэмждэг. Starter-ийн assertion-ууд (assertNotNull, муж) хэт сул тул код ажиллах боловч алдааг барьдаггүй.
