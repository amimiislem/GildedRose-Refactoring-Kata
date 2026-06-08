package com.gildedrose.strategy.impl;

import com.gildedrose.Item;

public class ConjuredItemStrategy extends NormalItemStrategy {
    @Override
    public void apply(Item item) {
        item.sellIn--;
        int decrease = getDecrease(item.sellIn);
        item.quality = Math.max(0, item.quality - decrease*2);
    }
}
