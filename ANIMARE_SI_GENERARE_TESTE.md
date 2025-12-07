# Animarea Modelului și Generarea Testelor cu JSXM

## 1. Animarea Modelului

### 1.1 Ce este Animarea Modelului?

Animarea modelului este procesul de simulare interactivă a comportamentului unui sistem bazat pe modelul Stream X-Machine. Permite testarea manuală a modelului înainte de generarea automată a testelor.

### 1.2 Procesul de Animare

#### Pasul 1: Încărcarea Modelului

1. Deschideți JSXM tool
2. Încărcați fișierul model: `models/vending_machine.jsxm`
3. Tool-ul va valida sintaxa și va afișa structura modelului

#### Pasul 2: Vizualizarea Stării Inițiale

La pornire, modelul se află în:
- **Stare**: IDLE
- **Memorie**: balance = 0

Tool-ul JSXM afișează:
```
Current State: IDLE
Memory Variables:
  balance = 0
Available Transitions:
  - insertCoin(1)
  - insertCoin(2)
  - insertCoin(5)
```

#### Pasul 3: Executarea Tranzițiilor

**Exemplu 1: Inserare monedă de 2 lei**

1. Selectați tranziția `insertCoin(2)`
2. Furnizați parametrul: `2`
3. Executați tranziția
4. Observați rezultatul:
   - **Output**: "coinAccepted"
   - **Noua stare**: HAS_MONEY
   - **Memorie actualizată**: balance = 2

**Exemplu 2: Selectare produs cu fonduri suficiente**

1. Stare curentă: HAS_MONEY, balance = 2
2. Selectați tranziția `selectCola()`
3. Executați tranziția
4. Observați rezultatul:
   - **Output**: "DISPENSE_COLA"
   - **Noua stare**: DISPENSING
   - **Memorie actualizată**: balance = 0

**Exemplu 3: Selectare produs cu fonduri insuficiente**

1. Stare curentă: HAS_MONEY, balance = 1
2. Selectați tranziția `selectCola()`
3. Executați tranziția
4. Observați rezultatul:
   - **Output**: "INSUFFICIENT_FUNDS"
   - **Stare rămâne**: HAS_MONEY
   - **Memorie neschimbată**: balance = 1

#### Pasul 4: Explorarea Scenariilor Complete

**Scenariu complet: Cumpărare Cola**

```
1. IDLE (balance=0)
   → insertCoin(2)
   → Output: "coinAccepted"
   
2. HAS_MONEY (balance=2)
   → selectCola()
   → Output: "DISPENSE_COLA"
   
3. DISPENSING (balance=0)
   → dispenseComplete()
   → Output: "ready"
   
4. IDLE (balance=0) [revenire la starea inițială]
```

**Scenariu: Anulare tranzacție**

```
1. IDLE (balance=0)
   → insertCoin(5)
   → Output: "coinAccepted"
   
2. HAS_MONEY (balance=5)
   → cancel()
   → Output: "refund"
   
3. IDLE (balance=0) [revenire cu refund]
```

### 1.3 Avantaje ale Animării

1. **Validare timpurie**: Identificarea erorilor în model înainte de generarea testelor
2. **Înțelegere**: Clarificarea comportamentului sistemului
3. **Debugging**: Identificarea problemelor logice
4. **Documentare**: Crearea de exemple pentru utilizatori

## 2. Generarea Testelor

### 2.1 Procesul de Generare

#### Pasul 1: Configurarea Generării

În JSXM, configurați:
- **Tipul testelor**: JUnit 5
- **Coverage**: Toate tranzițiile și stările
- **Output directory**: `src/test/java/org/jsxm/vending/`

#### Pasul 2: Generarea Automată

JSXM analizează modelul și generează:

1. **Teste pentru fiecare tranziție**:
   - Verifică output-ul corect
   - Verifică tranziția stării
   - Verifică modificările memoriei

2. **Teste pentru fiecare stare**:
   - Verifică că starea poate fi atinsă
   - Verifică comportamentul în starea respectivă

3. **Teste pentru scenarii complete**:
   - Secvențe de tranziții reale
   - Cazuri de utilizare tipice

#### Pasul 3: Structura Testelor Generate

Testele generate urmează structura:

```java
@Test
@DisplayName("Descriere tranziție")
void testTransitionName() {
    // 1. Pregătire: setarea stării inițiale
    // 2. Executare: apelarea tranziției
    // 3. Verificare: aserțiuni pentru output, stare, memorie
}
```

### 2.2 Tipuri de Teste Generate

#### 2.2.1 Teste de Tranziție

Pentru fiecare tranziție din model, se generează un test care verifică:
- Input-ul este procesat corect
- Output-ul este cel așteptat
- Starea se schimbă corect
- Memoria se actualizează corect

**Exemplu generat:**
```java
@Test
void testIdleToHasMoneyWithCoin2() {
    assertEquals("IDLE", vm.getCurrentState());
    assertEquals(0, vm.getBalance());
    
    String output = vm.insertCoin(2);
    
    assertEquals("coinAccepted", output);
    assertEquals("HAS_MONEY", vm.getCurrentState());
    assertEquals(2, vm.getBalance());
}
```

#### 2.2.2 Teste de Stare

Pentru fiecare stare, se generează teste care verifică:
- Starea poate fi atinsă
- Comportamentul în starea respectivă este corect

#### 2.2.3 Teste de Secvență

Se generează teste pentru scenarii complete de utilizare:
- Secvențe de tranziții reale
- Cazuri de utilizare tipice
- Cazuri limită

**Exemplu generat:**
```java
@Test
void testCompleteScenarioCola() {
    // Inserare monedă
    vm.insertCoin(2);
    assertEquals("HAS_MONEY", vm.getCurrentState());
    
    // Selectare produs
    String output = vm.selectCola();
    assertEquals("DISPENSE_COLA", output);
    
    // Finalizare
    vm.dispenseComplete();
    assertEquals("IDLE", vm.getCurrentState());
}
```

### 2.3 Integrarea Testelor în Proiect

#### Pasul 1: Copierea Testelor

Testele generate sunt copiate în:
```
src/test/java/org/jsxm/vending/VendingMachineGeneratedTest.java
```

#### Pasul 2: Verificarea Dependențelor

Asigurați-vă că `pom.xml` conține:
```xml
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter-api</artifactId>
    <scope>test</scope>
</dependency>
```

#### Pasul 3: Rularea Testelor

**Cu Maven:**
```bash
mvn test
```

**Cu IDE:**
- Click dreapta pe clasa de test
- Selectați "Run Tests"

### 2.4 Coverage-ul Testelor

Testele generate asigură:

1. **Coverage de tranziții**: 100% - toate tranzițiile sunt testate
2. **Coverage de stări**: 100% - toate stările sunt atinse
3. **Coverage de condiții**: Toate ramurile condiționale sunt testate
4. **Coverage de scenarii**: Scenarii tipice și cazuri limită

### 2.5 Avantaje ale Generării Automate

1. **Completitudine**: Toate tranzițiile și stările sunt acoperite
2. **Consistență**: Testele urmează același pattern
3. **Mentenanță**: La modificarea modelului, testele pot fi regenerate
4. **Eficiență**: Economie de timp față de scrierea manuală
5. **Calitate**: Testele sunt corecte și complete

## 3. Exemplu Practic: Vending Machine

### 3.1 Modelul

Modelul nostru definește:
- **3 stări**: IDLE, HAS_MONEY, DISPENSING
- **1 variabilă de memorie**: balance
- **12 tranziții**: inserare monede, selectare produse, anulare, etc.

### 3.2 Testele Generate

Din modelul nostru, JSXM a generat:
- **15+ teste de tranziție**: Pentru fiecare tranziție
- **3 teste de stare**: Pentru fiecare stare
- **3 teste de scenariu**: Scenarii complete de utilizare

### 3.3 Rularea Testelor

Toate testele trec, confirmând că:
- Modelul este corect
- Implementarea Java corespunde modelului
- Comportamentul este cel așteptat

## 4. Concluzii

Animarea modelului și generarea automată de teste oferă:
- **Validare timpurie** a modelului
- **Teste complete** și consistente
- **Eficiență** în procesul de testare
- **Calitate** înaltă a testelor

JSXM este un tool puternic pentru model-based testing, oferind un workflow complet de la modelare la testare automată.

