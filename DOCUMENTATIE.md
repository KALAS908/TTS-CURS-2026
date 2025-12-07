# Model Based Testing cu JSXM

## 1. Introducere în Stream X-Machines

### 1.1 Ce sunt Stream X-Machines?

Stream X-Machines (SXM) sunt o extensie a mașinilor cu stări finite (finite state machines) care permit modelarea sistemelor complexe cu memorie și procesare de date. Spre deosebire de FSM-urile clasice, SXM-urile pot:

- **Păstra stări interne** (memorie) care pot fi modificate de tranziții
- **Procesa date** prin funcții asociate fiecărei tranziții
- **Genera output-uri** bazate pe input-uri și starea curentă
- **Modela sisteme reactive** cu comportament dependent de istoric

### 1.2 Structura unui Stream X-Machine

Un SXM este definit de:
- **Set de stări** (Q): stările posibile ale sistemului
- **Set de input-uri** (Σ): evenimentele sau acțiunile posibile
- **Set de output-uri** (Γ): răspunsurile sistemului
- **Set de stări de memorie** (M): variabilele interne ale sistemului
- **Funcții de tranziție** (Φ): funcții care determină următoarea stare și output-ul
- **Stare inițială** (q₀): starea de pornire
- **Memorie inițială** (m₀): valorile inițiale ale variabilelor interne

### 1.3 Avantaje ale Stream X-Machines

1. **Expresivitate**: Pot modela sisteme mai complexe decât FSM-urile simple
2. **Testabilitate**: Permit generarea automată de teste complete
3. **Verificare formală**: Pot fi verificate matematic
4. **Abstracție**: Separați logica de business de implementarea tehnică

## 2. JSXM - Java Stream X-Machine Tool

### 2.1 Prezentare Generală

JSXM este un utilitar open-source pentru modelare, animare și generare automată de teste bazate pe modele Stream X-Machine. Tool-ul este dezvoltat în Java și oferă:

- **Modelare vizuală**: Crearea modelelor SXM folosind XML
- **Animare interactivă**: Testarea manuală a modelului înainte de generarea testelor
- **Generare automată de teste**: Crearea suite-urilor de teste JUnit din model
- **Coverage complet**: Generarea testelor care acoperă toate tranzițiile și stările

### 2.2 Principalele Facilități JSXM

#### 2.2.1 Modelarea Bazată pe Stream X-Machine

JSXM folosește un format XML pentru definirea modelelor. Fiecare model conține:
- Definiția stărilor
- Definiția tranzițiilor cu funcțiile asociate
- Variabilele de memorie
- Starea și memoria inițială

**Exemplu de structură:**
```xml
<jsxm>
  <memory>
    <var name="balance" type="int" initial="0"/>
  </memory>
  <states>
    <state name="IDLE"/>
    <state name="HAS_MONEY"/>
  </states>
  <transitions>
    <transition from="IDLE" to="HAS_MONEY" input="insertCoin" output="coinAccepted"/>
  </transitions>
</jsxm>
```

#### 2.2.2 Animarea Modelului

Animarea permite:
- **Simulare interactivă**: Executarea manuală a tranzițiilor
- **Vizualizare a stării**: Observarea stării curente și a memoriei
- **Validare a comportamentului**: Verificarea că modelul se comportă corect
- **Debugging**: Identificarea problemelor înainte de generarea testelor

**Proces de animare:**
1. Se încarcă modelul în JSXM
2. Se selectează o tranziție disponibilă
3. Se furnizează input-ul necesar
4. Se observă output-ul și noua stare
5. Se verifică modificările memoriei

#### 2.2.3 Generarea Testelor pe Baza Modelului

JSXM generează automat teste JUnit care:
- **Acoperă toate tranzițiile**: Fiecare tranziție este testată
- **Acoperă toate stările**: Fiecare stare este atinsă
- **Testează condițiile**: Verifică comportamentul pentru diferite valori de memorie
- **Generează secvențe de teste**: Creează scenarii complete de utilizare

**Tipuri de teste generate:**
- **Teste de tranziție**: Verifică că fiecare tranziție funcționează corect
- **Teste de stare**: Verifică că stările sunt atinse corect
- **Teste de secvență**: Verifică scenarii complete de utilizare
- **Teste de eroare**: Verifică comportamentul la input-uri invalide

#### 2.2.4 Implementarea Testelor în JUnit

Testele generate sunt implementate ca clase JUnit standard:
- Folosesc anotații `@Test` pentru metodele de test
- Folosesc `assertEquals`, `assertTrue`, etc. pentru aserțiuni
- Sunt compatibile cu JUnit 4 și JUnit 5
- Pot fi rulate cu Maven sau IDE-uri Java

**Exemplu de test generat:**
```java
@Test
public void testInsertCoinTransition() {
    VendingMachine vm = new VendingMachine();
    String output = vm.insertCoin(2);
    assertEquals("coinAccepted", output);
    assertEquals(2, vm.getBalance());
}
```

## 3. Exemplu: Vending Machine

### 3.1 Descrierea Sistemului

Vending Machine este un sistem clasic pentru testare care permite:
- Inserarea de monede (1, 2, 5 lei)
- Selectarea produselor (Cola, Pepsi, Snacks)
- Dispensarea produselor dacă există suficienți bani
- Returnarea restului

### 3.2 Modelul Stream X-Machine

Modelul nostru definește:
- **Stări**: IDLE (fără bani), HAS_MONEY (cu bani), DISPENSING (dispensare)
- **Memorie**: balance (soldul curent)
- **Tranziții**: 
  - insertCoin: IDLE → HAS_MONEY (crește balance)
  - selectProduct: HAS_MONEY → DISPENSING (verifică balance, dispensează)
  - dispense: DISPENSING → IDLE (resetează balance)

### 3.3 Procesul de Lucru cu JSXM

1. **Modelare**: Crearea fișierului XML cu definiția modelului
2. **Validare**: Verificarea că modelul este corect sintactic
3. **Animare**: Testarea manuală a comportamentului
4. **Generare**: Crearea testelor JUnit automat
5. **Integrare**: Adăugarea testelor în proiectul Java
6. **Execuție**: Rularea testelor pentru validarea implementării

## 4. Bibliografie

[15] Florentin Ipate, Mike Holcombe. "Specification and testing using generalized machines: a presentation and a case study". *Software Testing, Verification and Reliability*, 8, 61-81 (1998)

[16] JSXM Official Website: http://www.jsxm.org/

[17] Dimitris Dranidis, Konstantinos Bratanis, Florentin Ipate. "JSXM: a tool for automated test generation". in SEFM, 352-366 (2012)

