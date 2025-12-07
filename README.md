# Vending Machine - Model Based Testing cu JSXM

Acest proiect demonstrează utilizarea **Model Based Testing** cu **JSXM** (Java Stream X-Machine) pentru testarea automată a unui vending machine.

## 📋 Structura Proiectului

```
VendingJSXM/
├── models/
│   └── vending_machine.jsxm          # Modelul Stream X-Machine
├── src/
│   ├── main/java/org/jsxm/vending/
│   │   ├── App.java                  # Aplicația principală
│   │   └── VendingMachine.java       # Implementarea mașinii de vending
│   └── test/java/org/jsxm/vending/
│       ├── AppTest.java              # Teste de bază
│       └── VendingMachineGeneratedTest.java  # Teste generate din model
├── DOCUMENTATIE.md                   # Documentație despre SXM și JSXM
├── ANIMARE_SI_GENERARE_TESTE.md      # Ghid pentru animare și generare teste
├── pom.xml                           # Configurație Maven
└── README.md                         # Acest fișier
```

## 🎯 Cerința 5: Model Based Testing cu JSXM

Acest proiect realizează:

1. ✅ **Prezentarea limbajului de modelare bazat pe stream X-machines**
2. ✅ **Prezentarea facilităților JSXM**:
   - Animarea modelului
   - Generarea testelor pe baza modelului
   - Implementarea testelor în JUnit
3. ✅ **Ilustrarea capabilităților cu exemple create de echipă**

## 📚 Documentație

### Documentație Principală

- **[DOCUMENTATIE.md](DOCUMENTATIE.md)** - Documentație completă despre:
  - Stream X-Machines (SXM)
  - JSXM tool și facilitățile sale
  - Modelarea bazată pe SXM
  - Generarea automată de teste
  - Implementarea în JUnit

- **[ANIMARE_SI_GENERARE_TESTE.md](ANIMARE_SI_GENERARE_TESTE.md)** - Ghid detaliat pentru:
  - Procesul de animare a modelului
  - Generarea testelor automat
  - Integrarea testelor în proiect
  - Exemple practice

## 🔧 Componente

### 1. Modelul JSXM

Fișierul `models/vending_machine.jsxm` conține modelul Stream X-Machine care definește:

- **Stări**: IDLE, HAS_MONEY, DISPENSING
- **Memorie**: balance (soldul curent)
- **Tranziții**: 
  - Inserare monede (1, 2, 5 lei)
  - Selectare produse (Cola, Pepsi, Snacks)
  - Anulare tranzacție
  - Finalizare dispensare

### 2. Implementarea Java

Clasa `VendingMachine.java` implementează comportamentul definit în model:
- Metode pentru inserare monede
- Metode pentru selectare produse
- Gestionarea stărilor și memoriei

### 3. Testele Generate

Clasa `VendingMachineGeneratedTest.java` conține teste generate automat din model:
- Teste pentru fiecare tranziție
- Teste pentru fiecare stare
- Teste pentru scenarii complete

## 🚀 Utilizare

### Comenzi Principale

**📖 Pentru lista completă de comenzi, consultați [COMENZI.md](COMENZI.md)**

#### Rularea Testelor

```bash
# Rulare toate testele (recomandat pentru prima rulare)
mvn clean test

# Rulare doar testele generate din model
mvn test -Dtest=VendingMachineGeneratedTest

# Rulare testele de bază
mvn test -Dtest=AppTest
```

#### Compilarea Proiectului

```bash
# Clean și compilare completă
mvn clean compile

# Compilare rapidă
mvn compile
```

#### Rularea Aplicației

```bash
mvn exec:java -Dexec.mainClass="org.jsxm.vending.App"
```

#### Workflow Complet (Recomandat)

```bash
# 1. Clean build
mvn clean

# 2. Compilare și testare
mvn compile test

# 3. Verificare rezultate
# Rezultat așteptat: Tests run: 20, Failures: 0, Errors: 0
```

## 📖 Exemple de Utilizare

### Exemplu 1: Cumpărare Cola

```java
VendingMachine vm = new VendingMachine();
vm.insertCoin(2);              // Inserare 2 lei
String result = vm.selectCola(); // Selectare Cola
// result = "DISPENSE_COLA"
vm.dispenseComplete();          // Finalizare
```

### Exemplu 2: Fonduri Insuficiente

```java
VendingMachine vm = new VendingMachine();
vm.insertCoin(1);              // Inserare doar 1 leu
String result = vm.selectCola(); // Selectare Cola (cost: 2 lei)
// result = "INSUFFICIENT_FUNDS"
```

### Exemplu 3: Anulare Tranzacție

```java
VendingMachine vm = new VendingMachine();
vm.insertCoin(5);              // Inserare 5 lei
String result = vm.cancel();    // Anulare
// result = "refund", balance = 0
```

## 🎓 Concepte Cheie

### Stream X-Machines (SXM)

SXM-urile sunt o extensie a mașinilor cu stări finite care permit:
- Păstrarea stărilor interne (memorie)
- Procesarea datelor prin funcții asociate tranzițiilor
- Generarea output-urilor bazate pe input-uri și stare

### JSXM Tool

JSXM oferă:
- **Modelare**: Crearea modelelor SXM folosind XML
- **Animare**: Testarea interactivă a modelului
- **Generare automată**: Crearea suite-urilor de teste JUnit
- **Coverage complet**: Acoperirea tuturor tranzițiilor și stărilor

## 📚 Bibliografie

[15] Florentin Ipate, Mike Holcombe. "Specification and testing using generalized machines: a presentation and a case study". *Software Testing, Verification and Reliability*, 8, 61-81 (1998)

[16] JSXM Official Website: http://www.jsxm.org/

[17] Dimitris Dranidis, Konstantinos Bratanis, Florentin Ipate. "JSXM: a tool for automated test generation". in SEFM, 352-366 (2012)

## 👥 Echipă

Proiect realizat de echipă de 3 studenți pentru cerința 5 - Model Based Testing cu JSXM.

## 📝 Observații

Pentru instalarea tool-ului JSXM, consultați documentul "JSXM installation instructions".

---

**Notă**: Acest proiect demonstrează utilizarea Model Based Testing cu JSXM pentru generarea automată de teste bazate pe modele Stream X-Machine.

