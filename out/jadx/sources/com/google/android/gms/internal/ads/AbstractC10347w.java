package com.google.android.gms.internal.ads;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.w */
/* JADX INFO: loaded from: classes14.dex */
public abstract /* synthetic */ class AbstractC10347w {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m74681a(Unsafe unsafe, Object obj, long j3, Object obj2, Object obj3) {
        while (!unsafe.compareAndSwapObject(obj, j3, obj2, obj3)) {
            if (unsafe.getObject(obj, j3) != obj2) {
                return false;
            }
        }
        return true;
    }
}
