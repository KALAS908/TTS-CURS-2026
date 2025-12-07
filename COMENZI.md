# Comenzi pentru Proiectul VendingJSXM

Acest document conține toate comenzile utile pentru lucrul cu proiectul Model Based Testing cu JSXM.

## 📋 Comenzi Maven de Bază

### 1. Compilare Proiect

```bash
# Compilare cod sursă
mvn compile

# Compilare cod sursă și teste
mvn compile test-compile

# Clean și compilare completă
mvn clean compile
```

### 2. Rulare Teste

```bash
# Rulare toate testele
mvn test

# Rulare testele generate din model
mvn test -Dtest=VendingMachineGeneratedTest

# Rulare testele de bază
mvn test -Dtest=AppTest

# Rulare testele cu output detaliat
mvn test -X

# Rulare testele și generare raport
mvn surefire-report:report
```

### 3. Clean Build

```bash
# Ștergere target/ și recompilare
mvn clean

# Clean și compilare
mvn clean compile

# Clean, compilare și testare
mvn clean test
```

### 4. Generare Rapoarte

```bash
# Generare raport testare
mvn surefire-report:report

# Raportul va fi disponibil în: target/site/surefire-report.html
```

### 5. Rulare Aplicație

```bash
# Rulare aplicația principală
mvn exec:java -Dexec.mainClass="org.jsxm.vending.App"

# Sau compilare și rulare manuală
mvn compile
java -cp target/classes org.jsxm.vending.App
```

## 🔧 Comenzi pentru JSXM Tool

### Instalare JSXM

**Notă**: Consultați documentul "JSXM installation instructions" pentru detalii complete.

```bash
# Descărcare JSXM (verificați http://www.jsxm.org/)
# Instalare conform instrucțiunilor oficiale
```

### Utilizare JSXM

```bash
# Deschidere JSXM tool
# (depinde de instalare - poate fi aplicație desktop sau web)

# Încărcare model
# File -> Open -> models/vending_machine.jsxm

# Animare model
# Selectați tranziții și executați manual

# Generare teste
# Tools -> Generate Tests -> JUnit 5
# Output: src/test/java/org/jsxm/vending/
```

## 📊 Comenzi pentru Verificare

### Verificare Structură Proiect

```bash
# Listare fișiere proiect
dir /s /b *.java
dir /s /b *.jsxm
dir /s /b *.md

# Verificare structură Maven
tree /F
```

### Verificare Teste

```bash
# Rulare testele cu output detaliat
mvn test -Dtest=VendingMachineGeneratedTest -X

# Verificare coverage (dacă este configurat)
mvn jacoco:report
```

## 🚀 Workflow Complet

### 1. Prima Rulare

```bash
# Clean build complet
mvn clean compile test-compile test
```

### 2. Dezvoltare Continuă

```bash
# Compilare rapidă
mvn compile

# Testare rapidă
mvn test

# Clean când este necesar
mvn clean test
```

### 3. Generare Raport Final

```bash
# Clean build
mvn clean

# Compilare și testare
mvn compile test

# Generare raport
mvn surefire-report:report

# Deschidere raport în browser
start target/site/surefire-report.html
```

## 📝 Comenzi Utile Suplimentare

### Verificare Versiune Maven

```bash
mvn --version
```

### Verificare Dependențe

```bash
# Listare dependențe
mvn dependency:tree

# Verificare dependențe actualizate
mvn versions:display-dependency-updates
```

### Package JAR

```bash
# Creare JAR
mvn package

# JAR-ul va fi în: target/VendingJSXM-1.0-SNAPSHOT.jar
```

### Install în Repository Local

```bash
# Instalare în repository Maven local
mvn install
```

## 🎯 Comenzi Recomandate pentru Prezentare

### Pentru Demonstrație

```bash
# 1. Clean build pentru a arăta procesul complet
mvn clean

# 2. Compilare
mvn compile

# 3. Rulare testele generate
mvn test -Dtest=VendingMachineGeneratedTest

# 4. Verificare rezultate
# Rezultat așteptat: Tests run: 18, Failures: 0, Errors: 0
```

### Pentru Documentație

```bash
# Generare site Maven (dacă este configurat)
mvn site

# Raport testare
mvn surefire-report:report
```

## ⚠️ Note Importante

1. **Java Version**: Proiectul necesită Java 17 (configurat în pom.xml)
2. **Maven**: Asigurați-vă că Maven este instalat și configurat
3. **JSXM Tool**: Pentru animare și generare teste, este necesar tool-ul JSXM instalat
4. **Testele**: Toate testele ar trebui să treacă (20/20 teste)

## 🔍 Troubleshooting

### Dacă testele eșuează

```bash
# Clean complet
mvn clean

# Recompilare
mvn clean compile test-compile

# Rulare testele din nou
mvn test
```

### Dacă există probleme de compilare

```bash
# Verificare versiune Java
java -version

# Verificare versiune Maven
mvn --version

# Clean și recompilare
mvn clean compile
```

## 📚 Resurse

- **Documentație Maven**: https://maven.apache.org/
- **Documentație JUnit 5**: https://junit.org/junit5/
- **JSXM Website**: http://www.jsxm.org/
- **JSXM Installation Instructions**: Consultați documentul oficial

