package com.p346my.tracker.personalize;

/* JADX INFO: loaded from: classes14.dex */
public final class PersonalizeItem {
    public final double discountPrice;
    public final int discountValue;
    public final String payload;
    public final double price;
    public final String sku;
    public final int value;

    PersonalizeItem(String str, String str2, double d3, double d4, int i3, int i4) {
        this.sku = str;
        this.payload = str2;
        this.price = d3;
        this.discountPrice = d4;
        this.value = i3;
        this.discountValue = i4;
    }
}
