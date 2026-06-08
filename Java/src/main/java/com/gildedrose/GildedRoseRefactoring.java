package com.gildedrose;

class GildedRoseRefactoring {
    Item[] items;

    public GildedRoseRefactoring(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            if ("Aged Brie".equals(item.name)
                || "Backstage passes to a TAFKAL80ETC concert".equals(item.name)) {
                    if (item.quality < 50) {
                        item.quality++;

                        if ("Backstage passes to a TAFKAL80ETC concert".equals(item.name)) {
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
                    }
                } else {
                if (item.quality > 0) {
                    if (!"Sulfuras, Hand of Ragnaros".equals(item.name)) {
                        item.quality--;
                    }
                }
            }

            if (!"Sulfuras, Hand of Ragnaros".equals(item.name)) {
                item.sellIn--;
            }

            if (item.sellIn < 0) {
                if ("Aged Brie".equals(item.name)) {
                    if (item.quality < 50) {
                        item.quality++;
                    }
                } else {
                    if ("Backstage passes to a TAFKAL80ETC concert".equals(item.name)) {
                        item.quality = 0;
                    } else {
                        if (item.quality > 0) {
                            if (!"Sulfuras, Hand of Ragnaros".equals(item.name)) {
                                item.quality--;
                            }
                        }
                    }
                }
            }
        }
    }
}
