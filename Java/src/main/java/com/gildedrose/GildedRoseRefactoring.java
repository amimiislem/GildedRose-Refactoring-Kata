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
            // quality
            if (BRIE.equals(item.name)) {
                if (item.quality < 50) {
                    item.quality++;
                }
            } else if (BACKSTAGE_PASSES.equals(item.name)) {
                if (item.quality < 50) {
                    item.quality++;
                    if (item.sellIn < 11) {
                        if (item.quality < 50) {
                            item.quality++;
                        }
                    }
                    if (item.sellIn < 6) {
                        if (item.quality < 50) {
                            item.quality++;
                        }
                    }
                }

            } else {
                if (item.quality > 0) {
                    item.quality--;
                }
            }
            // sellIn

            item.sellIn--;
            if (item.sellIn < 0) {
                if (BRIE.equals(item.name)) {
                    if (item.quality < 50) {
                        item.quality++;
                    }
                } else {
                    if (BACKSTAGE_PASSES.equals(item.name)) {
                        item.quality = 0;
                    } else {
                        if (item.quality > 0) {
                            item.quality--;
                        }
                    }
                }
            }
        }
    }
}
