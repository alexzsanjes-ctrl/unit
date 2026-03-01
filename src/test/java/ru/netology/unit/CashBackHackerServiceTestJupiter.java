package ru.netology.unit;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CashBackHackerServiceTestJupiter {

    @Test
    public void ShouldRemainIfAmountLessThousand() {
        CashBackHackerService cashBackHackerService = new CashBackHackerService();
        int amount = 900;

        int actual = cashBackHackerService.remain(amount);
        int expected = 100;

        assertEquals(expected, actual);
    }

    @Test
    public void ShouldNotRemainIfAmountIsThousand() {
        CashBackHackerService cashBackHackerService = new CashBackHackerService();
        int amount = 1000;

        int actual = cashBackHackerService.remain(amount);
        int expected = 0;

        assertEquals(expected, actual);
    }

    @Test
    public void ShouldRemainIfAmountBetweenOneAndTwoThousand() {
        CashBackHackerService cashBackHackerService = new CashBackHackerService();
        int amount = 1500;

        int actual = cashBackHackerService.remain(amount);
        int expected = 500;

        assertEquals(expected, actual);
    }
}
