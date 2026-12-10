package com.p346my.tracker.ads;

import com.p346my.tracker.obfuscated.AbstractC18197j0;

/* JADX INFO: loaded from: classes4.dex */
public final class AdEvent extends AbstractC18197j0 {
    public final String adFormat;
    public final String adId;
    public final String currency;
    public final int network;
    public final String placementId;
    public final double revenue;
    public final String source;

    AdEvent(int i3, int i4, double d3, String str, String str2, String str3, String str4, String str5) {
        super(i3);
        this.network = i4;
        this.revenue = d3;
        this.currency = str;
        this.source = str2;
        this.placementId = str3;
        this.adId = str4;
        this.adFormat = str5;
    }
}
