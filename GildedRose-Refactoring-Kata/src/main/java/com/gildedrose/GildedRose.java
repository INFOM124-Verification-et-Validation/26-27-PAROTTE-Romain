package com.gildedrose;

class GildedRose {
    Item[] items;
    private int MAX_ITEM_QUALITY=50;
    private int MIN_ITEM_QUALITY=0;
    private enum ItemType{
        FineAging,
        Legendary,
        Conjured,
        Anticipated,
        Common;
        }
private ItemType getItemType(Item item){
    String name = item.name;
    switch(name){
        case "Aged Brie":
            return ItemType.FineAging;
        case "Backstage passes to a TAFKAL80ETC concert":
            return ItemType.Anticipated;
        case "Sulfuras, Hand of Ragnaros":
            return ItemType.Legendary;
        default:
            if(name.contains("Conjured")){return ItemType.Conjured;}
            return ItemType.Common;
    }}
    public GildedRose(Item[] items) {
        this.items = items;
    }

    private boolean isItemExpired(Item item){
        return !(item.sellIn>0);
    }

    private void commonItem(Item item){
        if (isItemExpired(item)){
            for (int i = 0; i < 2 && item.quality > MIN_ITEM_QUALITY; i++) {
                item.quality--;
            }
            return;
        }
        item.sellIn--;
        if (item.quality>MIN_ITEM_QUALITY){
            item.quality--;
        }
    }
    private void anticipatedItem(Item item){
        if(isItemExpired(item)){
            item.quality=MIN_ITEM_QUALITY;
            return;
        }
        item.sellIn--;
        if (item.sellIn<6){
            for (int i = 0; i < 3 && item.quality < MAX_ITEM_QUALITY; i++) {
                item.quality++;
            }
            return;
        }
        if (item.sellIn<11){
            for (int i = 0; i < 2 && item.quality <MAX_ITEM_QUALITY; i++) {
                item.quality++;
            }
            return;
        }
        if (item.quality<MAX_ITEM_QUALITY){
            item.quality++;
        }
    }
    private void conjuredItem(Item item){
        if (isItemExpired(item)){
            for (int i = 0; i < 4 && item.quality > MIN_ITEM_QUALITY; i++) {
                item.quality--;
            }
            return;
        }
        item.sellIn--;
        for (int i = 0; i < 2 && item.quality > MIN_ITEM_QUALITY; i++) {
            item.quality--;
        }
    }
    private void legendaryItem(Item item){
        return;
    }
    private void fineAgingItem(Item item){
        if(item.quality>=MAX_ITEM_QUALITY){return;}
        item.quality++;
    }
    public void updateQuality() {
        for (Item item : items) {
            switch (getItemType(item)) {
                case Common:
                    commonItem(item);
                    break;
                case Conjured:
                    conjuredItem(item);
                    break;
                case Anticipated:
                    anticipatedItem(item);
                    break;
                case FineAging:
                    fineAgingItem(item);
                    break;
                case Legendary:
                    legendaryItem(item);
            }
        }
    }
}
