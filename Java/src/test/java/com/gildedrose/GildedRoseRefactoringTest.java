package com.gildedrose;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

class GildedRoseRefactoringTest {

    Item[] stub = new Item[] {
        new Item("+5 Dexterity Vest", 10, 20), //
        new Item("Aged Brie", 2, 0), //
        new Item("Elixir of the Mongoose", 5, 7), //
        new Item("Sulfuras, Hand of Ragnaros", 0, 80), //
        new Item("Sulfuras, Hand of Ragnaros", -1, 80),
        new Item("Backstage passes to a TAFKAL80ETC concert", 15, 20),
        new Item("Backstage passes to a TAFKAL80ETC concert", 10, 49),
        new Item("Backstage passes to a TAFKAL80ETC concert", 5, 49),

        // this conjured item does not work properly yet
        //new Item("Conjured Mana Cake", 3, 6)
    };
    Item[] clone = Arrays.stream(stub).map(ele -> new Item(ele.name, ele.sellIn, ele.quality)).toArray(Item[]::new);


    @Test
    void updateQuality() {
        GildedRose gildedRose = new GildedRose(stub);
        GildedRoseRefactoring gildedRoseRefactoring = new GildedRoseRefactoring(clone);
        int days = 100;
        for (int i = 0; i < days; i++) {
            gildedRose.updateQuality();
            List<Integer> stubQuality = Arrays.stream(stub).map(ele -> ele.quality).collect(Collectors.toList());
            List<Integer> stubSellIn= Arrays.stream(stub).map(ele -> ele.sellIn).collect(Collectors.toList());
            gildedRoseRefactoring.updateQuality();
            List<Integer> cloneQuality = Arrays.stream(clone).map(ele -> ele.quality).collect(Collectors.toList());
            List<Integer> cloneSellIn= Arrays.stream(clone).map(ele -> ele.sellIn).collect(Collectors.toList());
            Assertions.assertEquals(stubQuality,cloneQuality);
            Assertions.assertEquals(stubSellIn,cloneSellIn);
        }
    }
}
