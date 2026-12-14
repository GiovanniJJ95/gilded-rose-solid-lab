package com.gildedrose;

class GildedRose {
    Item[] items;
    private final AlertSender alertSender;

    public GildedRose(Item[] items, AlertSender alertSender) {
        this.items = items;
        this.alertSender = alertSender;
    }

    public void updateQuality() {
        for (Item item : items) {
            int qualityBefore = item.quality;
            ShelfItems.of(item).endOfDay();
            if (qualityBefore > 0 && item.quality == 0) {
                alertSender.send(item);
            }
        }
    }
}
