package com.google.android.gms.internal.mlkit_language_id;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class zzlr {

    @Nullable
    private static zzlr zza;

    private zzlr() {
    }

    public static synchronized zzlr zza() {
        try {
            if (zza == null) {
                zza = new zzlr();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }
}
