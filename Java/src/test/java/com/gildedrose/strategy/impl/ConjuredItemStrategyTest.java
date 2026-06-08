package com.gildedrose.strategy.impl;

import com.gildedrose.Item;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConjuredItemStrategyTest {

    private final ConjuredItemStrategy conjuredItemStrategy = new ConjuredItemStrategy();
    private final NormalItemStrategy normalItemStrategy = new NormalItemStrategy();

    @Test
    public void applyPositiveSellInTest(){
        Item normalItem = new Item("Normal Mana Cake",5,10);
        Item conjuredItem = new Item("Conjured Mana Cake",5,10);
        int days = 5;
        for (int i = 0; i < 5; i++) {
            conjuredItemStrategy.apply(conjuredItem);
            normalItemStrategy.apply(normalItem);
        }

        assertEquals(conjuredItem.quality, normalItem.quality-days);
    }


    @Test
    public void applyNegativeSellInTest(){
        Item normalItem = new Item("Normal Mana Cake",2,100);
        Item conjuredItem = new Item("Conjured Mana Cake",2,100);
        int days = 5;
        int decrease = 0;
        for (int i = 0; i < days; i++) {
            conjuredItemStrategy.apply(conjuredItem);
            normalItemStrategy.apply(normalItem);
            decrease+= (normalItem.sellIn < 0) ? 2 : 1;
        }
        assertEquals(conjuredItem.quality, normalItem.quality-decrease);
    }


    @Test
    public void applyTillZeroQualityTest(){
        Item normalItem = new Item("Normal Mana Cake",2,10);
        Item conjuredItem = new Item("Conjured Mana Cake",2,10);
        int days = 50;
        for (int i = 0; i < days; i++) {
            conjuredItemStrategy.apply(conjuredItem);
            normalItemStrategy.apply(normalItem);
        }
        assertEquals(0, conjuredItem.quality);
    }

}
