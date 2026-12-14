package com.gildedrose;

class ShelfItems {
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String CONJURED = "Conjured";
    private static final String FRESH_FISH = "Fresh Fish";

    static ShelfItem of(Item item) {
        if (item.name.equals(SULFURAS)) {
            return new LegendaryItem(item);
        }
        if (item.name.equals(AGED_BRIE)) {
            return new AgedBrie(item);
        }
        if (item.name.equals(BACKSTAGE_PASS)) {
            return new BackstagePass(item);
        }
        if (item.name.startsWith(CONJURED)) {
            return new ConjuredItem(item);
        }
        if (item.name.equals(FRESH_FISH)) {
            return new FreshFish(item);
        }
        return new NormalItem(item);
    }
}
