package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class zzgzm extends IOException {
    private boolean zza;

    public zzgzm(IOException iOException) {
        super(iOException.getMessage(), iOException);
    }

    public zzgzm(String str) {
        super(str);
    }

    final void zza() {
        this.zza = true;
    }

    final boolean zzb() {
        return this.zza;
    }
}
