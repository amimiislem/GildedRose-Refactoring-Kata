package com.gildedrose;

import com.gildedrose.strategy.ItemType;

import java.util.Arrays;

class GildedRoseRefactoring {

    Item[] items;

    public GildedRoseRefactoring(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        Arrays.asList(items).forEach(item -> ItemType.getStrategyByItemName(item.name).apply(item));
    }


}
