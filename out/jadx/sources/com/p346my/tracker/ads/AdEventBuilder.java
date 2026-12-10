package com.p346my.tracker.ads;

/* JADX INFO: loaded from: classes5.dex */
public final class AdEventBuilder {

    /* JADX INFO: renamed from: a */
    final int f129687a;

    /* JADX INFO: renamed from: b */
    final int f129688b;

    /* JADX INFO: renamed from: c */
    final double f129689c;

    /* JADX INFO: renamed from: d */
    final String f129690d;

    /* JADX INFO: renamed from: e */
    String f129691e;

    /* JADX INFO: renamed from: f */
    String f129692f;

    /* JADX INFO: renamed from: g */
    String f129693g;

    /* JADX INFO: renamed from: h */
    String f129694h;

    private AdEventBuilder(int i3, int i4, double d3, String str) {
        this.f129687a = i3;
        this.f129688b = i4;
        this.f129689c = d3;
        this.f129690d = str;
    }

    public static AdEventBuilder newClickBuilder(int i3) {
        return new AdEventBuilder(18, i3, Double.NaN, null);
    }

    public static AdEventBuilder newImpressionBuilder(int i3) {
        return new AdEventBuilder(17, i3, Double.NaN, null);
    }

    public static AdEventBuilder newRevenueBuilder(int i3, double d3, String str) {
        return new AdEventBuilder(19, i3, d3, str);
    }

    public AdEvent build() {
        return new AdEvent(this.f129687a, this.f129688b, this.f129689c, this.f129690d, this.f129691e, this.f129692f, this.f129693g, this.f129694h);
    }

    public AdEventBuilder withAdFormat(String str) {
        this.f129694h = str;
        return this;
    }

    public AdEventBuilder withAdId(String str) {
        this.f129693g = str;
        return this;
    }

    public AdEventBuilder withPlacementId(String str) {
        this.f129692f = str;
        return this;
    }

    public AdEventBuilder withSource(String str) {
        this.f129691e = str;
        return this;
    }
}
