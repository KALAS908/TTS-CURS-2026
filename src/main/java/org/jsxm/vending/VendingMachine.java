package org.jsxm.vending;

/**
 * Implementare Vending Machine bazată pe modelul Stream X-Machine
 * 
 * Stări:
 * - IDLE: Stare inițială, fără bani
 * - HAS_MONEY: Utilizatorul a introdus bani
 * - DISPENSING: Mașina dispensează produsul
 */
public class VendingMachine {

    private int balance = 0;
    private String currentState = "IDLE";

    /**
     * Inserare monedă în mașină
     * @param amount valoarea monedei (1, 2, sau 5 lei)
     * @return "coinAccepted" dacă moneda este acceptată
     */
    public String insertCoin(int amount) {
        if (amount == 1 || amount == 2 || amount == 5) {
            balance += amount;
            currentState = "HAS_MONEY";
            return "coinAccepted";
        }
        return "invalidCoin";
    }

    /**
     * Selectare Cola (cost: 2 lei)
     * @return "DISPENSE_COLA" dacă există suficienți bani, altfel "INSUFFICIENT_FUNDS"
     */
    public String selectCola() {
        if (balance >= 2) {
            balance -= 2;
            currentState = "DISPENSING";
            return "DISPENSE_COLA";
        }
        return "INSUFFICIENT_FUNDS";
    }

    /**
     * Selectare Pepsi (cost: 2 lei)
     * @return "DISPENSE_PEPSI" dacă există suficienți bani, altfel "INSUFFICIENT_FUNDS"
     */
    public String selectPepsi() {
        if (balance >= 2) {
            balance -= 2;
            currentState = "DISPENSING";
            return "DISPENSE_PEPSI";
        }
        return "INSUFFICIENT_FUNDS";
    }

    /**
     * Selectare Snacks (cost: 5 lei)
     * @return "DISPENSE_SNACKS" dacă există suficienți bani, altfel "INSUFFICIENT_FUNDS"
     */
    public String selectSnacks() {
        if (balance >= 5) {
            balance -= 5;
            currentState = "DISPENSING";
            return "DISPENSE_SNACKS";
        }
        return "INSUFFICIENT_FUNDS";
    }

    /**
     * Finalizare dispensare - revenire la starea IDLE
     * @return "ready"
     */
    public String dispenseComplete() {
        currentState = "IDLE";
        return "ready";
    }

    /**
     * Anulare tranzacție - returnare bani și revenire la IDLE
     * @return "refund"
     */
    public String cancel() {
        balance = 0;
        currentState = "IDLE";
        return "refund";
    }

    /**
     * Obține soldul curent
     * @return soldul curent
     */
    public int getBalance() {
        return balance;
    }

    /**
     * Obține starea curentă
     * @return starea curentă
     */
    public String getCurrentState() {
        return currentState;
    }

    /**
     * Metodă pentru compatibilitate cu testele vechi
     * @deprecated Folosiți selectPepsi() în loc
     */
    @Deprecated
    public String selectPepsiTwistMax() {
        return selectPepsi();
    }
}
