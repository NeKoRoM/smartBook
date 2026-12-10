package com.google.android.gms.internal.mlkit_language_id_common;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class zzlu {

    @Nullable
    private static zzlu zza;

    private zzlu() {
    }

    public static synchronized zzlu zza() {
        try {
            if (zza == null) {
                zza = new zzlu();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }
}
