package com.gildedrose.strategy.impl;

import com.gildedrose.Item;
import com.gildedrose.strategy.BaseStrategy;

public class BrieStrategy implements BaseStrategy {
    @Override
    public void apply(Item item) {
        item.sellIn--;
        int increase = (item.sellIn < 0) ? 2 : 1;
        item.quality = Math.min(50, item.quality + increase);
    }
}
