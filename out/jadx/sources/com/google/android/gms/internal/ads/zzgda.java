package com.google.android.gms.internal.ads;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes14.dex */
public final /* synthetic */ class zzgda {
    public static /* synthetic */ boolean zza(Unsafe unsafe, Object obj, long j3, Object obj2, Object obj3) {
        while (!AbstractC10347w.m74681a(unsafe, obj, j3, obj2, obj3)) {
            if (unsafe.getObject(obj, j3) != obj2) {
                return false;
            }
        }
        return true;
    }
}
