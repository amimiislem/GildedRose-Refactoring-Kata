package com.gildedrose.strategy.impl;

import com.gildedrose.Item;
import com.gildedrose.strategy.BaseStrategy;

public class BackStagePassesStrategy implements BaseStrategy {
    @Override
    public void apply(Item item) {
        item.sellIn--;
        if (item.sellIn < 0) {
            item.quality = 0;
        } else {
            int bonus = (item.sellIn < 5) ? 3 : (item.sellIn < 10) ? 2 : 1;
            item.quality = Math.min(50, item.quality + bonus);
        }
    }
}
