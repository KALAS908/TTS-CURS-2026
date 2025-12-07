package org.jsxm.vending;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Teste generate automat din modelul JSXM pentru Vending Machine
 * 
 * Aceste teste sunt generate pe baza modelului Stream X-Machine definit în
 * models/vending_machine.jsxm și acoperă toate tranzițiile și stările modelului.
 */
@DisplayName("Teste generate din model JSXM - Vending Machine")
public class VendingMachineGeneratedTest {

    private VendingMachine vm;

    @BeforeEach
    void setUp() {
        vm = new VendingMachine();
    }

    // ============================================
    // Teste pentru tranzițiile din starea IDLE
    // ============================================

    @Test
    @DisplayName("Test: IDLE -> HAS_MONEY cu insertCoin(1)")
    void testIdleToHasMoneyWithCoin1() {
        // Stare inițială: IDLE, balance = 0
        assertEquals("IDLE", vm.getCurrentState());
        assertEquals(0, vm.getBalance());

        // Executare tranziție: insertCoin(1)
        String output = vm.insertCoin(1);

        // Verificare output și stare finală
        assertEquals("coinAccepted", output);
        assertEquals("HAS_MONEY", vm.getCurrentState());
        assertEquals(1, vm.getBalance());
    }

    @Test
    @DisplayName("Test: IDLE -> HAS_MONEY cu insertCoin(2)")
    void testIdleToHasMoneyWithCoin2() {
        assertEquals("IDLE", vm.getCurrentState());
        assertEquals(0, vm.getBalance());

        String output = vm.insertCoin(2);

        assertEquals("coinAccepted", output);
        assertEquals("HAS_MONEY", vm.getCurrentState());
        assertEquals(2, vm.getBalance());
    }

    @Test
    @DisplayName("Test: IDLE -> HAS_MONEY cu insertCoin(5)")
    void testIdleToHasMoneyWithCoin5() {
        assertEquals("IDLE", vm.getCurrentState());
        assertEquals(0, vm.getBalance());

        String output = vm.insertCoin(5);

        assertEquals("coinAccepted", output);
        assertEquals("HAS_MONEY", vm.getCurrentState());
        assertEquals(5, vm.getBalance());
    }

    // ============================================
    // Teste pentru tranzițiile din starea HAS_MONEY
    // ============================================

    @Test
    @DisplayName("Test: HAS_MONEY -> HAS_MONEY cu insertCoin(1)")
    void testHasMoneyToHasMoneyWithCoin1() {
        // Pregătire: trecere la HAS_MONEY
        vm.insertCoin(2);
        assertEquals("HAS_MONEY", vm.getCurrentState());
        assertEquals(2, vm.getBalance());

        // Executare tranziție: insertCoin(1)
        String output = vm.insertCoin(1);

        // Verificare
        assertEquals("coinAccepted", output);
        assertEquals("HAS_MONEY", vm.getCurrentState());
        assertEquals(3, vm.getBalance());
    }

    @Test
    @DisplayName("Test: HAS_MONEY -> DISPENSING cu selectCola() - fonduri suficiente")
    void testHasMoneyToDispensingWithColaSufficientFunds() {
        // Pregătire: inserare 2 lei
        vm.insertCoin(2);
        assertEquals("HAS_MONEY", vm.getCurrentState());
        assertEquals(2, vm.getBalance());

        // Executare tranziție: selectCola()
        String output = vm.selectCola();

        // Verificare
        assertEquals("DISPENSE_COLA", output);
        assertEquals("DISPENSING", vm.getCurrentState());
        assertEquals(0, vm.getBalance());
    }

    @Test
    @DisplayName("Test: HAS_MONEY -> HAS_MONEY cu selectCola() - fonduri insuficiente")
    void testHasMoneyToHasMoneyWithColaInsufficientFunds() {
        // Pregătire: inserare doar 1 leu
        vm.insertCoin(1);
        assertEquals("HAS_MONEY", vm.getCurrentState());
        assertEquals(1, vm.getBalance());

        // Executare tranziție: selectCola()
        String output = vm.selectCola();

        // Verificare
        assertEquals("INSUFFICIENT_FUNDS", output);
        assertEquals("HAS_MONEY", vm.getCurrentState());
        assertEquals(1, vm.getBalance()); // Balance rămâne neschimbat
    }

    @Test
    @DisplayName("Test: HAS_MONEY -> DISPENSING cu selectPepsi() - fonduri suficiente")
    void testHasMoneyToDispensingWithPepsiSufficientFunds() {
        // Pregătire: inserare 2 lei
        vm.insertCoin(2);
        assertEquals("HAS_MONEY", vm.getCurrentState());
        assertEquals(2, vm.getBalance());

        // Executare tranziție: selectPepsi()
        String output = vm.selectPepsi();

        // Verificare
        assertEquals("DISPENSE_PEPSI", output);
        assertEquals("DISPENSING", vm.getCurrentState());
        assertEquals(0, vm.getBalance());
    }

    @Test
    @DisplayName("Test: HAS_MONEY -> HAS_MONEY cu selectPepsi() - fonduri insuficiente")
    void testHasMoneyToHasMoneyWithPepsiInsufficientFunds() {
        // Pregătire: inserare doar 1 leu
        vm.insertCoin(1);
        assertEquals("HAS_MONEY", vm.getCurrentState());
        assertEquals(1, vm.getBalance());

        // Executare tranziție: selectPepsi()
        String output = vm.selectPepsi();

        // Verificare
        assertEquals("INSUFFICIENT_FUNDS", output);
        assertEquals("HAS_MONEY", vm.getCurrentState());
        assertEquals(1, vm.getBalance());
    }

    @Test
    @DisplayName("Test: HAS_MONEY -> DISPENSING cu selectSnacks() - fonduri suficiente")
    void testHasMoneyToDispensingWithSnacksSufficientFunds() {
        // Pregătire: inserare 5 lei
        vm.insertCoin(5);
        assertEquals("HAS_MONEY", vm.getCurrentState());
        assertEquals(5, vm.getBalance());

        // Executare tranziție: selectSnacks()
        String output = vm.selectSnacks();

        // Verificare
        assertEquals("DISPENSE_SNACKS", output);
        assertEquals("DISPENSING", vm.getCurrentState());
        assertEquals(0, vm.getBalance());
    }

    @Test
    @DisplayName("Test: HAS_MONEY -> HAS_MONEY cu selectSnacks() - fonduri insuficiente")
    void testHasMoneyToHasMoneyWithSnacksInsufficientFunds() {
        // Pregătire: inserare doar 2 lei
        vm.insertCoin(2);
        assertEquals("HAS_MONEY", vm.getCurrentState());
        assertEquals(2, vm.getBalance());

        // Executare tranziție: selectSnacks()
        String output = vm.selectSnacks();

        // Verificare
        assertEquals("INSUFFICIENT_FUNDS", output);
        assertEquals("HAS_MONEY", vm.getCurrentState());
        assertEquals(2, vm.getBalance());
    }

    @Test
    @DisplayName("Test: HAS_MONEY -> IDLE cu cancel()")
    void testHasMoneyToIdleWithCancel() {
        // Pregătire: inserare bani
        vm.insertCoin(5);
        assertEquals("HAS_MONEY", vm.getCurrentState());
        assertEquals(5, vm.getBalance());

        // Executare tranziție: cancel()
        String output = vm.cancel();

        // Verificare
        assertEquals("refund", output);
        assertEquals("IDLE", vm.getCurrentState());
        assertEquals(0, vm.getBalance());
    }

    // ============================================
    // Teste pentru tranzițiile din starea DISPENSING
    // ============================================

    @Test
    @DisplayName("Test: DISPENSING -> IDLE cu dispenseComplete()")
    void testDispensingToIdleWithDispenseComplete() {
        // Pregătire: inserare bani și selectare produs
        vm.insertCoin(2);
        vm.selectCola();
        assertEquals("DISPENSING", vm.getCurrentState());
        assertEquals(0, vm.getBalance());

        // Executare tranziție: dispenseComplete()
        String output = vm.dispenseComplete();

        // Verificare
        assertEquals("ready", output);
        assertEquals("IDLE", vm.getCurrentState());
        assertEquals(0, vm.getBalance());
    }

    // ============================================
    // Teste pentru secvențe complete (scenarii)
    // ============================================

    @Test
    @DisplayName("Scenariu complet: Inserare monedă -> Selectare Cola -> Dispensare")
    void testCompleteScenarioCola() {
        // Pas 1: Inserare monedă
        String output1 = vm.insertCoin(2);
        assertEquals("coinAccepted", output1);
        assertEquals("HAS_MONEY", vm.getCurrentState());
        assertEquals(2, vm.getBalance());

        // Pas 2: Selectare Cola
        String output2 = vm.selectCola();
        assertEquals("DISPENSE_COLA", output2);
        assertEquals("DISPENSING", vm.getCurrentState());
        assertEquals(0, vm.getBalance());

        // Pas 3: Finalizare dispensare
        String output3 = vm.dispenseComplete();
        assertEquals("ready", output3);
        assertEquals("IDLE", vm.getCurrentState());
        assertEquals(0, vm.getBalance());
    }

    @Test
    @DisplayName("Scenariu complet: Inserare multiple monede -> Selectare Snacks")
    void testCompleteScenarioMultipleCoins() {
        // Pas 1: Inserare prima monedă
        vm.insertCoin(2);
        assertEquals("HAS_MONEY", vm.getCurrentState());
        assertEquals(2, vm.getBalance());

        // Pas 2: Inserare a doua monedă
        vm.insertCoin(2);
        assertEquals("HAS_MONEY", vm.getCurrentState());
        assertEquals(4, vm.getBalance());

        // Pas 3: Inserare a treia monedă
        vm.insertCoin(1);
        assertEquals("HAS_MONEY", vm.getCurrentState());
        assertEquals(5, vm.getBalance());

        // Pas 4: Selectare Snacks
        String output = vm.selectSnacks();
        assertEquals("DISPENSE_SNACKS", output);
        assertEquals("DISPENSING", vm.getCurrentState());
        assertEquals(0, vm.getBalance());
    }

    @Test
    @DisplayName("Scenariu: Fonduri insuficiente -> Anulare")
    void testScenarioInsufficientFundsThenCancel() {
        // Pas 1: Inserare monedă insuficientă
        vm.insertCoin(1);
        assertEquals("HAS_MONEY", vm.getCurrentState());
        assertEquals(1, vm.getBalance());

        // Pas 2: Încercare selectare produs (fonduri insuficiente)
        String output1 = vm.selectCola();
        assertEquals("INSUFFICIENT_FUNDS", output1);
        assertEquals("HAS_MONEY", vm.getCurrentState());
        assertEquals(1, vm.getBalance());

        // Pas 3: Anulare tranzacție
        String output2 = vm.cancel();
        assertEquals("refund", output2);
        assertEquals("IDLE", vm.getCurrentState());
        assertEquals(0, vm.getBalance());
    }

    // ============================================
    // Teste pentru acoperirea stărilor
    // ============================================

    @Test
    @DisplayName("Verificare: Starea IDLE este starea inițială")
    void testInitialStateIsIdle() {
        assertEquals("IDLE", vm.getCurrentState());
        assertEquals(0, vm.getBalance());
    }

    @Test
    @DisplayName("Verificare: Starea HAS_MONEY este atinsă")
    void testHasMoneyStateIsReached() {
        vm.insertCoin(2);
        assertEquals("HAS_MONEY", vm.getCurrentState());
        assertTrue(vm.getBalance() > 0);
    }

    @Test
    @DisplayName("Verificare: Starea DISPENSING este atinsă")
    void testDispensingStateIsReached() {
        vm.insertCoin(2);
        vm.selectCola();
        assertEquals("DISPENSING", vm.getCurrentState());
    }
}

