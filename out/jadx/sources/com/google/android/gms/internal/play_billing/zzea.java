package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.ads.AbstractC10347w;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class zzea {
    public static /* synthetic */ boolean zza(Unsafe unsafe, Object obj, long j3, Object obj2, Object obj3) {
        while (!AbstractC10347w.m74681a(unsafe, obj, j3, obj2, obj3)) {
            if (unsafe.getObject(obj, j3) != obj2) {
                return false;
            }
        }
        return true;
    }
}
