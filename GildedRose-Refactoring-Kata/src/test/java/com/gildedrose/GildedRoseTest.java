package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    @Test
    void foo() {
        Item[] items = new Item[] { new Item("foo", 0, 0) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals("foo", app.items[0].name);
    }

    @Test
    void commonItemNormalAge(){
        Item[] items = new Item[] { new Item("sword", 1, 1) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(0, app.items[0].quality);
        assertEquals(0, app.items[0].sellIn);
    }
    @Test
    void commonItemFastAge(){
        Item[] items = new Item[] { new Item("sword", 0, 3) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(1, app.items[0].quality);
        assertEquals(0, app.items[0].sellIn);
    }
    @Test
    void conjuredItemFastAge(){
        Item[] items = new Item[] { new Item("Conjured sword", 0, 5) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(1, app.items[0].quality);
        assertEquals(0, app.items[0].sellIn);
    }
    @Test
    void commonItemNotBellow0(){
        Item[] items = new Item[] { new Item("sword", 0, 0) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(0, app.items[0].quality);
        assertEquals(0, app.items[0].sellIn);
    }
    @Test
    void conjuredItemNormalAge(){
        Item[] items = new Item[] { new Item("Conjured sword", 1, 5) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(3, app.items[0].quality);
        assertEquals(0, app.items[0].sellIn);
    }
    @Test
    void conjuredItemNotBellow0(){
        Item[] items = new Item[] { new Item("Conjured sword", 1, 0) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(0, app.items[0].quality);
        assertEquals(0, app.items[0].sellIn);
    }
    @Test
    void LegendaryItemNoAge(){
        Item[] items = new Item[] { new Item("Sulfuras, Hand of Ragnaros", 3, 80) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(80, app.items[0].quality);
        assertEquals(3, app.items[0].sellIn);
    }
    @Test
    void FineAgingNoIncrease(){
        Item[] items = new Item[] { new Item("Aged Brie", 3, 50) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(50, app.items[0].quality);
        assertEquals(3, app.items[0].sellIn);
    }
    @Test
    void FineAging(){
        Item[] items = new Item[] { new Item("Aged Brie", 3, 49) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(50, app.items[0].quality);
        assertEquals(3, app.items[0].sellIn);
    }
    @Test
    void AnticipatedExpire(){
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 0, 50) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(0, app.items[0].quality);
        assertEquals(0, app.items[0].sellIn);
    }
    @Test
    void AnticipatedNormal(){
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 14, 0) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(1, app.items[0].quality);
        assertEquals(13, app.items[0].sellIn);
    }
    @Test
    void AnticipatedFast(){
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 9, 0) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(2, app.items[0].quality);
        assertEquals(8, app.items[0].sellIn);
    }
    void AnticipatedFastest(){
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 1, 0) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(3, app.items[0].quality);
        assertEquals(0, app.items[0].sellIn);
    }
}
