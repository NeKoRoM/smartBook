package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes14.dex */
public final class zzui {
    private static final AtomicLong zza = new AtomicLong();

    public zzui(long j3, zzgi zzgiVar, long j4) {
        Uri uri = zzgiVar.zza;
        Collections.emptyMap();
    }

    public zzui(long j3, zzgi zzgiVar, Uri uri, Map map, long j4, long j5, long j6) {
    }

    public static long zza() {
        return zza.getAndIncrement();
    }
}
