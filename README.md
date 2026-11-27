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

## A: Амьд мутантуудын ангилал (эхлэл, 46 амьд мутант)

Эх сурвалж: `results/pit-start-mutations.xml` (PIT-ийн SURVIVED мутантууд).

| Мөр | Мутаци (PIT-ийн тайлбар) | Мутатор | Ангилал | Арга хэмжээ | Үндэслэл |
|---|---|---|---|---|---|
| 20 | changed conditional boundary (`letterGrade`) | ConditionalsBoundaryMutator | Тест дутуу | Зааг утгын тест нэмнэ (B2): заагийн яг утга ба түүнээс нэгээр доош/дээш | Нөхцөлийн заагийг өөрчлөхөд бодит зан төлөв өөрчлөгддөг, зааг утгыг тест шалгаагүй тул тест дутуу. |
| 20 | changed conditional boundary (`letterGrade`) | ConditionalsBoundaryMutator | Тест дутуу | Зааг утгын тест нэмнэ (B2): заагийн яг утга ба түүнээс нэгээр доош/дээш | Нөхцөлийн заагийг өөрчлөхөд бодит зан төлөв өөрчлөгддөг, зааг утгыг тест шалгаагүй тул тест дутуу. |
| 23 | changed conditional boundary (`letterGrade`) | ConditionalsBoundaryMutator | Тест дутуу | Зааг утгын тест нэмнэ (B2): заагийн яг утга ба түүнээс нэгээр доош/дээш | Нөхцөлийн заагийг өөрчлөхөд бодит зан төлөв өөрчлөгддөг, зааг утгыг тест шалгаагүй тул тест дутуу. |
| 23 | replaced return value with "" for mn/edu/must/sqat/ScholarshipCalculator::letterGrade (`letterGrade`) | EmptyObjectReturnValsMutator | Тест дутуу | assertNotNull/муж шалгалтыг яг утгын assertEquals болгоно (B1) | Буцаах утгыг сольсон ч тест анзаараагүй — assertion сул тул тест дутуу. |
| 23 | removed conditional - replaced comparison check with false (`letterGrade`) | RemoveConditionalMutator_ORDER_ELSE | Тест дутуу | Нөхцөл үнэн/худал хоёр талыг яг утгаар шалгана (B1+B2) | Нөхцөлийн үр дүн эргэхэд буцаах утга өөрчлөгддөг, assertion сул тул тест дутуу. |
| 23 | removed conditional - replaced comparison check with true (`letterGrade`) | RemoveConditionalMutator_ORDER_IF | Тест дутуу | Нөхцөл үнэн/худал хоёр талыг яг утгаар шалгана (B1+B2) | Нөхцөлийн үр дүн эргэхэд буцаах утга өөрчлөгддөг, assertion сул тул тест дутуу. |
| 24 | changed conditional boundary (`letterGrade`) | ConditionalsBoundaryMutator | Тест дутуу | Зааг утгын тест нэмнэ (B2): заагийн яг утга ба түүнээс нэгээр доош/дээш | Нөхцөлийн заагийг өөрчлөхөд бодит зан төлөв өөрчлөгддөг, зааг утгыг тест шалгаагүй тул тест дутуу. |
| 24 | replaced return value with "" for mn/edu/must/sqat/ScholarshipCalculator::letterGrade (`letterGrade`) | EmptyObjectReturnValsMutator | Тест дутуу | assertNotNull/муж шалгалтыг яг утгын assertEquals болгоно (B1) | Буцаах утгыг сольсон ч тест анзаараагүй — assertion сул тул тест дутуу. |
| 24 | removed conditional - replaced comparison check with false (`letterGrade`) | RemoveConditionalMutator_ORDER_ELSE | Тест дутуу | Нөхцөл үнэн/худал хоёр талыг яг утгаар шалгана (B1+B2) | Нөхцөлийн үр дүн эргэхэд буцаах утга өөрчлөгддөг, assertion сул тул тест дутуу. |
| 24 | removed conditional - replaced comparison check with true (`letterGrade`) | RemoveConditionalMutator_ORDER_IF | Тест дутуу | Нөхцөл үнэн/худал хоёр талыг яг утгаар шалгана (B1+B2) | Нөхцөлийн үр дүн эргэхэд буцаах утга өөрчлөгддөг, assertion сул тул тест дутуу. |
| 25 | changed conditional boundary (`letterGrade`) | ConditionalsBoundaryMutator | Тест дутуу | Зааг утгын тест нэмнэ (B2): заагийн яг утга ба түүнээс нэгээр доош/дээш | Нөхцөлийн заагийг өөрчлөхөд бодит зан төлөв өөрчлөгддөг, зааг утгыг тест шалгаагүй тул тест дутуу. |
| 25 | replaced return value with "" for mn/edu/must/sqat/ScholarshipCalculator::letterGrade (`letterGrade`) | EmptyObjectReturnValsMutator | Тест дутуу | assertNotNull/муж шалгалтыг яг утгын assertEquals болгоно (B1) | Буцаах утгыг сольсон ч тест анзаараагүй — assertion сул тул тест дутуу. |
| 25 | removed conditional - replaced comparison check with false (`letterGrade`) | RemoveConditionalMutator_ORDER_ELSE | Тест дутуу | Нөхцөл үнэн/худал хоёр талыг яг утгаар шалгана (B1+B2) | Нөхцөлийн үр дүн эргэхэд буцаах утга өөрчлөгддөг, assertion сул тул тест дутуу. |
| 25 | removed conditional - replaced comparison check with true (`letterGrade`) | RemoveConditionalMutator_ORDER_IF | Тест дутуу | Нөхцөл үнэн/худал хоёр талыг яг утгаар шалгана (B1+B2) | Нөхцөлийн үр дүн эргэхэд буцаах утга өөрчлөгддөг, assertion сул тул тест дутуу. |
| 26 | changed conditional boundary (`letterGrade`) | ConditionalsBoundaryMutator | Тест дутуу | Зааг утгын тест нэмнэ (B2): заагийн яг утга ба түүнээс нэгээр доош/дээш | Нөхцөлийн заагийг өөрчлөхөд бодит зан төлөв өөрчлөгддөг, зааг утгыг тест шалгаагүй тул тест дутуу. |
| 26 | replaced return value with "" for mn/edu/must/sqat/ScholarshipCalculator::letterGrade (`letterGrade`) | EmptyObjectReturnValsMutator | Тест дутуу | assertNotNull/муж шалгалтыг яг утгын assertEquals болгоно (B1) | Буцаах утгыг сольсон ч тест анзаараагүй — assertion сул тул тест дутуу. |
| 26 | removed conditional - replaced comparison check with false (`letterGrade`) | RemoveConditionalMutator_ORDER_ELSE | Тест дутуу | Нөхцөл үнэн/худал хоёр талыг яг утгаар шалгана (B1+B2) | Нөхцөлийн үр дүн эргэхэд буцаах утга өөрчлөгддөг, assertion сул тул тест дутуу. |
| 26 | removed conditional - replaced comparison check with true (`letterGrade`) | RemoveConditionalMutator_ORDER_IF | Тест дутуу | Нөхцөл үнэн/худал хоёр талыг яг утгаар шалгана (B1+B2) | Нөхцөлийн үр дүн эргэхэд буцаах утга өөрчлөгддөг, assertion сул тул тест дутуу. |
| 27 | replaced return value with "" for mn/edu/must/sqat/ScholarshipCalculator::letterGrade (`letterGrade`) | EmptyObjectReturnValsMutator | Тест дутуу | assertNotNull/муж шалгалтыг яг утгын assertEquals болгоно (B1) | Буцаах утгыг сольсон ч тест анзаараагүй — assertion сул тул тест дутуу. |
| 36 | Changed switch default to be first case (`gpa`) | SwitchMutator | Тест дутуу | Яг утгын тест нэмнэ | Зан төлөв өөрчлөгддөг тул тест дутуу (equivalent биш). |
| 38 | Replaced double addition with subtraction (`gpa`) | MathMutator | Тест дутуу | Голчийг яг тоогоор шалгана (assertEquals, delta) | Арифметик өөрчлөгдөхөд үр дүн өөрчлөгддөг, зөвхөн муж шалгасан тул тест дутуу. |
| 40 | Replaced double addition with subtraction (`gpa`) | MathMutator | Тест дутуу | Голчийг яг тоогоор шалгана (assertEquals, delta) | Арифметик өөрчлөгдөхөд үр дүн өөрчлөгддөг, зөвхөн муж шалгасан тул тест дутуу. |
| 44 | replaced double return with 0.0d for mn/edu/must/sqat/ScholarshipCalculator::gpa (`gpa`) | PrimitiveReturnsMutator | Тест дутуу | assertNotNull/муж шалгалтыг яг утгын assertEquals болгоно (B1) | Буцаах утгыг сольсон ч тест анзаараагүй — assertion сул тул тест дутуу. |
| 48 | changed conditional boundary (`scholarship`) | ConditionalsBoundaryMutator | Тест дутуу | Зааг утгын тест нэмнэ (B2): заагийн яг утга ба түүнээс нэгээр доош/дээш | Нөхцөлийн заагийг өөрчлөхөд бодит зан төлөв өөрчлөгддөг, зааг утгыг тест шалгаагүй тул тест дутуу. |
| 48 | changed conditional boundary (`scholarship`) | ConditionalsBoundaryMutator | Тест дутуу | Зааг утгын тест нэмнэ (B2): заагийн яг утга ба түүнээс нэгээр доош/дээш | Нөхцөлийн заагийг өөрчлөхөд бодит зан төлөв өөрчлөгддөг, зааг утгыг тест шалгаагүй тул тест дутуу. |
| 48 | removed conditional - replaced comparison check with true (`scholarship`) | RemoveConditionalMutator_ORDER_IF | Тест дутуу | Нөхцөл үнэн/худал хоёр талыг яг утгаар шалгана (B1+B2) | Нөхцөлийн үр дүн эргэхэд буцаах утга өөрчлөгддөг, assertion сул тул тест дутуу. |
| 51 | removed conditional - replaced equality check with false (`scholarship`) | RemoveConditionalMutator_EQUAL_ELSE | Тест дутуу | Нөхцөл үнэн/худал хоёр талыг яг утгаар шалгана (B1+B2) | Нөхцөлийн үр дүн эргэхэд буцаах утга өөрчлөгддөг, assertion сул тул тест дутуу. |
| 51 | removed conditional - replaced equality check with true (`scholarship`) | RemoveConditionalMutator_EQUAL_IF | Тест дутуу | Нөхцөл үнэн/худал хоёр талыг яг утгаар шалгана (B1+B2) | Нөхцөлийн үр дүн эргэхэд буцаах утга өөрчлөгддөг, assertion сул тул тест дутуу. |
| 52 | changed conditional boundary (`scholarship`) | ConditionalsBoundaryMutator | Тест дутуу | Зааг утгын тест нэмнэ (B2): заагийн яг утга ба түүнээс нэгээр доош/дээш | Нөхцөлийн заагийг өөрчлөхөд бодит зан төлөв өөрчлөгддөг, зааг утгыг тест шалгаагүй тул тест дутуу. |
| 52 | changed conditional boundary (`scholarship`) | ConditionalsBoundaryMutator | Тест дутуу | Зааг утгын тест нэмнэ (B2): заагийн яг утга ба түүнээс нэгээр доош/дээш | Нөхцөлийн заагийг өөрчлөхөд бодит зан төлөв өөрчлөгддөг, зааг утгыг тест шалгаагүй тул тест дутуу. |
| 52 | replaced int return with 0 for mn/edu/must/sqat/ScholarshipCalculator::scholarship (`scholarship`) | PrimitiveReturnsMutator | Тест дутуу | assertNotNull/муж шалгалтыг яг утгын assertEquals болгоно (B1) | Буцаах утгыг сольсон ч тест анзаараагүй — assertion сул тул тест дутуу. |
| 52 | removed conditional - replaced comparison check with false (`scholarship`) | RemoveConditionalMutator_ORDER_ELSE | Тест дутуу | Нөхцөл үнэн/худал хоёр талыг яг утгаар шалгана (B1+B2) | Нөхцөлийн үр дүн эргэхэд буцаах утга өөрчлөгддөг, assertion сул тул тест дутуу. |
| 52 | removed conditional - replaced comparison check with false (`scholarship`) | RemoveConditionalMutator_ORDER_ELSE | Тест дутуу | Нөхцөл үнэн/худал хоёр талыг яг утгаар шалгана (B1+B2) | Нөхцөлийн үр дүн эргэхэд буцаах утга өөрчлөгддөг, assertion сул тул тест дутуу. |
| 52 | removed conditional - replaced comparison check with true (`scholarship`) | RemoveConditionalMutator_ORDER_IF | Тест дутуу | Нөхцөл үнэн/худал хоёр талыг яг утгаар шалгана (B1+B2) | Нөхцөлийн үр дүн эргэхэд буцаах утга өөрчлөгддөг, assertion сул тул тест дутуу. |
| 52 | removed conditional - replaced comparison check with true (`scholarship`) | RemoveConditionalMutator_ORDER_IF | Тест дутуу | Нөхцөл үнэн/худал хоёр талыг яг утгаар шалгана (B1+B2) | Нөхцөлийн үр дүн эргэхэд буцаах утга өөрчлөгддөг, assertion сул тул тест дутуу. |
| 53 | changed conditional boundary (`scholarship`) | ConditionalsBoundaryMutator | Тест дутуу | Зааг утгын тест нэмнэ (B2): заагийн яг утга ба түүнээс нэгээр доош/дээш | Нөхцөлийн заагийг өөрчлөхөд бодит зан төлөв өөрчлөгддөг, зааг утгыг тест шалгаагүй тул тест дутуу. |
| 53 | changed conditional boundary (`scholarship`) | ConditionalsBoundaryMutator | Тест дутуу | Зааг утгын тест нэмнэ (B2): заагийн яг утга ба түүнээс нэгээр доош/дээш | Нөхцөлийн заагийг өөрчлөхөд бодит зан төлөв өөрчлөгддөг, зааг утгыг тест шалгаагүй тул тест дутуу. |
| 53 | replaced int return with 0 for mn/edu/must/sqat/ScholarshipCalculator::scholarship (`scholarship`) | PrimitiveReturnsMutator | Тест дутуу | assertNotNull/муж шалгалтыг яг утгын assertEquals болгоно (B1) | Буцаах утгыг сольсон ч тест анзаараагүй — assertion сул тул тест дутуу. |
| 53 | removed conditional - replaced comparison check with false (`scholarship`) | RemoveConditionalMutator_ORDER_ELSE | Тест дутуу | Нөхцөл үнэн/худал хоёр талыг яг утгаар шалгана (B1+B2) | Нөхцөлийн үр дүн эргэхэд буцаах утга өөрчлөгддөг, assertion сул тул тест дутуу. |
| 53 | removed conditional - replaced comparison check with false (`scholarship`) | RemoveConditionalMutator_ORDER_ELSE | Тест дутуу | Нөхцөл үнэн/худал хоёр талыг яг утгаар шалгана (B1+B2) | Нөхцөлийн үр дүн эргэхэд буцаах утга өөрчлөгддөг, assertion сул тул тест дутуу. |
| 53 | removed conditional - replaced comparison check with true (`scholarship`) | RemoveConditionalMutator_ORDER_IF | Тест дутуу | Нөхцөл үнэн/худал хоёр талыг яг утгаар шалгана (B1+B2) | Нөхцөлийн үр дүн эргэхэд буцаах утга өөрчлөгддөг, assertion сул тул тест дутуу. |
| 53 | removed conditional - replaced comparison check with true (`scholarship`) | RemoveConditionalMutator_ORDER_IF | Тест дутуу | Нөхцөл үнэн/худал хоёр талыг яг утгаар шалгана (B1+B2) | Нөхцөлийн үр дүн эргэхэд буцаах утга өөрчлөгддөг, assertion сул тул тест дутуу. |
| 54 | changed conditional boundary (`scholarship`) | ConditionalsBoundaryMutator | Тест дутуу | Зааг утгын тест нэмнэ (B2): заагийн яг утга ба түүнээс нэгээр доош/дээш | Нөхцөлийн заагийг өөрчлөхөд бодит зан төлөв өөрчлөгддөг, зааг утгыг тест шалгаагүй тул тест дутуу. |
| 54 | replaced int return with 0 for mn/edu/must/sqat/ScholarshipCalculator::scholarship (`scholarship`) | PrimitiveReturnsMutator | Тест дутуу | assertNotNull/муж шалгалтыг яг утгын assertEquals болгоно (B1) | Буцаах утгыг сольсон ч тест анзаараагүй — assertion сул тул тест дутуу. |
| 54 | removed conditional - replaced comparison check with false (`scholarship`) | RemoveConditionalMutator_ORDER_ELSE | Тест дутуу | Нөхцөл үнэн/худал хоёр талыг яг утгаар шалгана (B1+B2) | Нөхцөлийн үр дүн эргэхэд буцаах утга өөрчлөгддөг, assertion сул тул тест дутуу. |
| 54 | removed conditional - replaced comparison check with true (`scholarship`) | RemoveConditionalMutator_ORDER_IF | Тест дутуу | Нөхцөл үнэн/худал хоёр талыг яг утгаар шалгана (B1+B2) | Нөхцөлийн үр дүн эргэхэд буцаах утга өөрчлөгддөг, assertion сул тул тест дутуу. |

Бүгдийг "Тест дутуу" гэж ангилсан: эдгээр мутант бүр бодит зан төлөвийг өөрчилдөг (өөр үсэг, өөр хувь, өөр голч буцаана), гэтэл Starter-ийн тест зөвхөн `assertNotNull` / муж шалгадаг тул ялгаж чадаагүй.

## B: Тестүүдийг хүчтэй болгосон — гурван хэмжилт

| Үе шат | Мутант | Killed | Survived | Mutation Coverage | Гаралт |
|---|---|---|---|---|---|
| Эхлэл | 63 | 17 | 46 | 27% | `results/pit-start.txt` |
| B1 (яг утгын assertion) | 63 | 45 | 18 | 71% | `results/pit-B1.txt` |
| B2 (зааг утгууд) | 63 | 63 | 0 | 100% | `results/pit-B2.txt` |

- **B1:** `assertNotNull` болон муж шалгалтуудыг яг утгын `assertEquals` болгосон (`letterGrade`, `gpa` (delta 1e-9), `scholarship`).
- **B2:** зааг утгууд (90/89.99, 80/79.99, 70/69.99, 60/59.99, 0, 100), scholarship-ийн 3.8/15, 3.4/12, 3.0 заагууд, оролтын хязгаар (gpa 0 ба 4, credits 0), gpa-гийн switch-ийн бүх үсэг нэмсэн.

Эцэст нь амьд мутант үлдээгүй.

![PIT эцсийн тайлан](images/pit-final.png)

## C: Гар мутант (PIT-гүйгээр)

`scholarship()` дахь `gpa >= 3.8` → `gpa > 3.8` болгож `mvn test` ажиллуулсан (`results/mvn-test-manual-mutant.txt`).

- Унасан тест: `java`, `scholarship_tier100_boundaries`
- Алдааны мөр: `org.opentest4j.AssertionFailedError: expected: <100> but was: <70>`; `[ERROR]   ScholarshipCalculatorTest.scholarship_tier100_boundaries:114 expected: <100> but was: <70>`
- Учир нь B2-ийн `assertEquals(100, calc.scholarship(3.8, 15, false))` заагийн яг утгыг шалгадаг. Мутацитай код 70 буцаана. Дараа нь `git restore src/main`-ээр буцаасан, мутацитай код commit хийгээгүй.

### Өөрийн EQUIVALENT мутант

`gpa()` доторх `switch`-ээс `default: break;` мөрийг устгав. Ямар ч тест барихгүй: `letterGrade` нь зөвхөн "A","B","C","D","F" буцаадаг, "F" нь `default`-д орж `total`-д юу ч нэмдэггүй тул `default`-гүй бол ч "F" дээр юу ч хийгдэхгүй. Ажиглагдах зан төлөв ижил тул equivalent.

## Дүгнэлт

Эхлээд Line coverage 100% байсан ч Mutation Coverage ердөө 27% байлаа; B1-ийн дараа 71%, B2-ийн дараа 100% болсон. Хамралт нь тест кодыг ажиллуулсан эсэхийг хэмждэг, харин mutation score нь тест кодын өөрчлөлтийг илрүүлж чадаж байгааг хэмждэг. Тиймээс 100% хамралттай ч сул assertion-тай багц алдааг барьж чадахгүй. B1 нь буцаах утгын мутантуудыг, B2 нь зааг утгын мутантуудыг барьсан. Гар мутант (`gpa > 3.8`) зөвхөн заагийн тестээр унасан нь зааг утгын тестийн үнэ цэнийг харуулна. AI-гаар тест бичүүлбэл тэр нь олон мөрийг хамарсан, гэхдээ assertion нь сул эсвэл зөвхөн энгийн утгуудыг шалгасан тест гаргаж болно, хамралтын тоо үүнийг илрүүлэхгүй. Mutation score нь AI-ийн тест үнэхээр зан төлөвийг шалгаж байгааг объектив хэмжинэ. Иймд AI-ийн бичсэн тестийг хамралтаар биш, mutation score-оор шалгаж, амьд мутантуудыг буцаан тест болгох хэрэгтэй.
