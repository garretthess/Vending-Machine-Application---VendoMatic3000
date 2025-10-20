package com.techelevator;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class MachineInventoryTest {

    // Testing for non-void methods

    @Test
    public void selectionValidReturnsTrue() throws IOException {
        MachineInventory mi = new MachineInventory();
        mi.createInventory();
        String selection = "A1";

        boolean expected = true;

        boolean actual = mi.isSelectionValid(selection);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void selectionInvalidReturnsFalse() throws IOException {
        MachineInventory mi = new MachineInventory();
        mi.createInventory();
        String selection = "A5";

        boolean expected = false;

        boolean actual = mi.isSelectionValid(selection);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void notEnoughFundsReturnsFalse() throws IOException {
        MachineInventory mi = new MachineInventory();
        mi.createInventory();
        double funds = 3.00f;
        String name = "Potato Crisps";

        boolean expected = false;

        boolean actual = mi.isFundsEnough(name, funds);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void enoughFundsReturnsTrue() throws IOException {
        MachineInventory mi = new MachineInventory();
        mi.createInventory();
        double funds = 10;
        String name = "Potato Crisps";

        boolean expected = true;

        boolean actual = mi.isFundsEnough(name, funds);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void stockZeroReturnsFalse() throws IOException{
        MachineInventory mi = new MachineInventory();
        mi.createInventory();
        int stock = 0;
        String name = "Potato Crisps";
        mi.nameStock.put(name, stock);

        boolean expected = false;
        boolean actual = mi.isItemInStock(name);

        Assertions.assertEquals(expected, actual);

    }

    @Test
    public void stockThreeReturnsTrue() throws IOException{
        MachineInventory mi = new MachineInventory();
        mi.createInventory();
        int stock = 3;
        String name = "Potato Crisps";
        mi.nameStock.put(name, stock);

        boolean expected = true;
        boolean actual = mi.isItemInStock(name);

        Assertions.assertEquals(expected, actual);

    }



}
