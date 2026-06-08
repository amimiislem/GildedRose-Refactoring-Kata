package com.gildedrose.strategy.impl;

import com.gildedrose.Item;
import com.gildedrose.strategy.BaseStrategy;

public class NormalItemStrategy implements BaseStrategy {
    @Override
    public void apply(Item item) {
        item.sellIn--;
        int decrease = getDecrease(item.sellIn);
        item.quality = Math.max(0, item.quality - decrease);
    }

    int getDecrease(int sellIn) {
        return (sellIn < 0) ? 2 : 1;
    }


}
