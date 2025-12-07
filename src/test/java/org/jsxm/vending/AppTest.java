package org.jsxm.vending;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class AppTest {

    /**
     * Rigorous Test :-)
     */
    @Test
    public void shouldAnswerWithTrue() {
        assertTrue(true);
    }

    @Test
    void buyPepsiWithEnoughMoney() {
        VendingMachine vm = new VendingMachine();
        vm.insertCoin(2);
        String result = vm.selectPepsi();
        assertEquals("DISPENSE_PEPSI", result);
        assertEquals(0, vm.getBalance());
    }
}
