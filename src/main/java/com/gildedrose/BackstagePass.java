package com.gildedrose;

class BackstagePass extends ShelfItem {
    private static final int BACKSTAGE_DOUBLE_INCREASE_DAYS = 10;
    private static final int BACKSTAGE_TRIPLE_INCREASE_DAYS = 5;

    BackstagePass(Item item) {
        super(item);
    }

    @Override
    protected void updateQuality() {
        if (hasPassedSellByDate()) {
            item.quality = MIN_QUALITY;
            return;
        }
        increaseQuality(backstagePassIncrease(item.sellIn));
    }

    private int backstagePassIncrease(int daysToConcert) {
        if (daysToConcert <= BACKSTAGE_TRIPLE_INCREASE_DAYS) {
            return 3;
        }
        if (daysToConcert <= BACKSTAGE_DOUBLE_INCREASE_DAYS) {
            return 2;
        }
        return 1;
    }
}
