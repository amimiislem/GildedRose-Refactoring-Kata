package com.gildedrose.strategy;

import com.gildedrose.strategy.impl.*;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public enum ItemType {
    SULFURAS("Sulfuras, Hand of Ragnaros", new SulfurasStrategy()),
    BACKSTAGE_PASSES("Backstage passes to a TAFKAL80ETC concert", new BackStagePassesStrategy()),
    BRIE("Aged Brie", new BrieStrategy()),
    CONJURED("Conjured Mana Cake",new ConjuredItemStrategy()),
    NORMAL_ITEM("", new NormalItemStrategy());


    private final String value;
    private final BaseStrategy strategy;

    ItemType(String value, BaseStrategy strategy) {
        this.value = value;
        this.strategy = strategy;
    }

    private static final Map<String, ItemType> data;

    static {
        data = Arrays.stream(values()).collect(Collectors.toConcurrentMap(ele -> ele.value, ele -> ele));
    }

    public static BaseStrategy getStrategyByItemName(String itemName) {
        return data.getOrDefault(itemName, NORMAL_ITEM).strategy;
    }
}
