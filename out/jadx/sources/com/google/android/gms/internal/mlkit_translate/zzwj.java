package com.google.android.gms.internal.mlkit_translate;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzwj {

    @Nullable
    private static zzwj zza;

    private zzwj() {
    }

    public static synchronized zzwj zza() {
        try {
            if (zza == null) {
                zza = new zzwj();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }

    public static final boolean zzb() {
        zza();
        return Boolean.parseBoolean("");
    }
}
