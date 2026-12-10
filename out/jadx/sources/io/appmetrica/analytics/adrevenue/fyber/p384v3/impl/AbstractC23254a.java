package io.appmetrica.analytics.adrevenue.fyber.p384v3.impl;

import com.fyber.fairbid.ads.PlacementType;

/* JADX INFO: renamed from: io.appmetrica.analytics.adrevenue.fyber.v3.impl.a */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class AbstractC23254a {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f162650a;

    static {
        int[] iArr = new int[PlacementType.values().length];
        f162650a = iArr;
        try {
            iArr[PlacementType.BANNER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f162650a[PlacementType.REWARDED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f162650a[PlacementType.INTERSTITIAL.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
