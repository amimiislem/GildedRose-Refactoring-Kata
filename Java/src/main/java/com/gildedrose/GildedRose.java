package com.gildedrose;

import com.gildedrose.strategy.ItemType;

import java.util.Arrays;

class GildedRose {

    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        Arrays.asList(items).forEach(item -> ItemType.getStrategyByItemName(item.name).apply(item));
    }


}
