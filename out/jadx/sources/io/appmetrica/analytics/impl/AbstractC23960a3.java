package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.billinginterface.internal.ProductType;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.a3 */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC23960a3 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f164335a;

    static {
        int[] iArr = new int[ProductType.values().length];
        f164335a = iArr;
        try {
            iArr[ProductType.INAPP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f164335a[ProductType.SUBS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
