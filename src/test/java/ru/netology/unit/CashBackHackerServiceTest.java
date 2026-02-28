package ru.netology.unit;

import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;


public class CashBackHackerServiceTest {

    @Test
   public void ShouldRemainIfAmountLessThousand() {
        CashBackHackerService cashBackHackerService = new CashBackHackerService();
        int amount = 900;

        int actual = cashBackHackerService.remain(amount);
        int expected = 100;

        assertEquals(actual, expected);
    }

    @Test
    public void ShouldNotRemainIfAmountIsThousand() {
        CashBackHackerService cashBackHackerService = new CashBackHackerService();
        int amount = 1000;

        int actual = cashBackHackerService.remain(amount);
        int expected = 0;

        assertEquals(actual, expected);
    }

    @Test
    public void ShouldRemainIfAmountBetweenOneAndTwoThousand() {
        CashBackHackerService cashBackHackerService = new CashBackHackerService();
        int amount = 1500;

        int actual = cashBackHackerService.remain(amount);
        int expected = 500;

        assertEquals(actual, expected);
    }
}
