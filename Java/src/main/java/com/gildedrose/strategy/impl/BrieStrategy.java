package com.gildedrose.strategy.impl;

import com.gildedrose.Item;
import com.gildedrose.strategy.BaseStrategy;

public class BrieStrategy implements BaseStrategy {
    @Override
    public void apply(Item item) {
        item.sellIn--;
        if (item.quality < 50) {
            item.quality++;
        }
        if (item.sellIn < 0 && item.quality < 50) {
            item.quality++;
        }
    }
}
