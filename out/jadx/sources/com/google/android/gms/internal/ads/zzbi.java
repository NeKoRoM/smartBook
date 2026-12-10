package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class zzbi extends Exception {
    public final int zza;
    public final long zzb;

    static {
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
    }

    protected zzbi(@Nullable String str, @Nullable Throwable th, int i3, Bundle bundle, long j3) {
        super(str, th);
        this.zza = i3;
        this.zzb = j3;
    }
}
