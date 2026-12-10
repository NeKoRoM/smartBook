package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class zzgw extends zzgu {
    public final int zzc;

    public zzgw(int i3, @Nullable String str, @Nullable IOException iOException, Map map, zzgi zzgiVar, byte[] bArr) {
        super("Response code: " + i3, iOException, zzgiVar, 2004, 1);
        this.zzc = i3;
    }
}
