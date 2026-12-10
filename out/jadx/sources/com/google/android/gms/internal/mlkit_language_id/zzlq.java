package com.google.android.gms.internal.mlkit_language_id;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzlq {

    @Nullable
    private static zzlp zza;

    public static synchronized zzlh zza(zzlb zzlbVar) {
        try {
            if (zza == null) {
                zza = new zzlp(null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (zzlh) zza.get(zzlbVar);
    }

    public static synchronized zzlh zzb(String str) {
        return zza(zzlb.zzd("play-services-mlkit-language-id").zzd());
    }
}
