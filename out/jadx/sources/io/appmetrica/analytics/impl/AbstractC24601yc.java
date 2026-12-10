package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdType;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.yc */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC24601yc {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f165995a;

    static {
        int[] iArr = new int[ModuleAdType.values().length];
        iArr[ModuleAdType.NATIVE.ordinal()] = 1;
        iArr[ModuleAdType.BANNER.ordinal()] = 2;
        iArr[ModuleAdType.REWARDED.ordinal()] = 3;
        iArr[ModuleAdType.INTERSTITIAL.ordinal()] = 4;
        iArr[ModuleAdType.MREC.ordinal()] = 5;
        iArr[ModuleAdType.OTHER.ordinal()] = 6;
        f165995a = iArr;
    }
}
