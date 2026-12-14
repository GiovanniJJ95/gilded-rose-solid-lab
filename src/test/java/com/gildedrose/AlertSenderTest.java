package com.gildedrose;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class AlertSenderTest {

    @Test
    void warnsAllisonWhenAnItemDropsToZero() {
        FakeAlertSender fake = new FakeAlertSender();
        Item vest = new Item("+5 Dexterity Vest", 5, 1);

        new GildedRose(new Item[] {vest}, fake).updateQuality();

        assertEquals(List.of("+5 Dexterity Vest"), fake.sent);
    }

    @Test
    void doesNotWarnAgainOnSubsequentNightsAtZero() {
        FakeAlertSender fake = new FakeAlertSender();
        Item vest = new Item("+5 Dexterity Vest", 5, 1);
        GildedRose inn = new GildedRose(new Item[] {vest}, fake);

        inn.updateQuality();
        inn.updateQuality();

        assertEquals(List.of("+5 Dexterity Vest"), fake.sent);
    }
}
