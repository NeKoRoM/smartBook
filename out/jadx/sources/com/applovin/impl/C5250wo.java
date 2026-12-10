package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.wo */
/* JADX INFO: loaded from: classes13.dex */
public final class C5250wo {

    /* JADX INFO: renamed from: a */
    public final int f60142a;

    /* JADX INFO: renamed from: b */
    public final C5096si[] f60143b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4391g8[] f60144c;

    /* JADX INFO: renamed from: d */
    public final Object f60145d;

    public C5250wo(C5096si[] c5096siArr, InterfaceC4391g8[] interfaceC4391g8Arr, Object obj) {
        this.f60143b = c5096siArr;
        this.f60144c = (InterfaceC4391g8[]) interfaceC4391g8Arr.clone();
        this.f60145d = obj;
        this.f60142a = c5096siArr.length;
    }

    /* JADX INFO: renamed from: a */
    public boolean m53596a(int i3) {
        return this.f60143b[i3] != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m53597a(C5250wo c5250wo) {
        if (c5250wo == null || c5250wo.f60144c.length != this.f60144c.length) {
            return false;
        }
        for (int i3 = 0; i3 < this.f60144c.length; i3++) {
            if (!m53598a(c5250wo, i3)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m53598a(C5250wo c5250wo, int i3) {
        return c5250wo != null && AbstractC5288xp.m53949a(this.f60143b[i3], c5250wo.f60143b[i3]) && AbstractC5288xp.m53949a(this.f60144c[i3], c5250wo.f60144c[i3]);
    }
}
