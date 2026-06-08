package com.gildedrose;

class GildedRoseRefactoring {
    public static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    public static final String BRIE = "Aged Brie";
    public static final String BACKSTAGE_PASSES = "Backstage passes to a TAFKAL80ETC concert";
    Item[] items;

    public GildedRoseRefactoring(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            if (SULFURAS.equals(item.name)) {
                continue;
            }
            item.sellIn--;

            if (BRIE.equals(item.name)) {
                brieItem(item);
            } else if (BACKSTAGE_PASSES.equals(item.name)) {
                backStagePassesItem(item);
            } else {
                normalItem(item);
            }
        }
    }

    private void brieItem(Item item) {
        if (item.quality < 50) {
            item.quality++;
        }
        if (item.sellIn < 0 && item.quality < 50) {
            item.quality++;
        }
    }

    private void backStagePassesItem(Item item) {
        if (item.quality < 50) {
            item.quality++;
            if (item.sellIn < 10 && item.quality < 50) {
                item.quality++;
            }
            if (item.sellIn < 5 && item.quality < 50) {
                item.quality++;
            }
        }
        if (item.sellIn < 0) {
            item.quality = 0;
        }
    }

    private void normalItem(Item item) {
        if (item.quality > 0) {
            item.quality--;
        }
        if (item.sellIn < 0 && item.quality > 0) {
            item.quality--;
        }
    }
}
