package com.gildedrose;

class FreshFish extends ShelfItem {
    FreshFish(Item item) {
        super(item);
    }

    @Override
    protected void updateQuality() {
        if (hasPassedSellByDate()) {
            item.quality = MIN_QUALITY;
            return;
        }
        decreaseQuality(3);
    }
}
