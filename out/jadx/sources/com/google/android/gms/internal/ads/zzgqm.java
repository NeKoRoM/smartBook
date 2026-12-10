package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes10.dex */
public final class zzgqm {
    static {
        int i3 = zzgvh.zza;
        try {
            zza();
        } catch (GeneralSecurityException e3) {
            throw new ExceptionInInitializerError(e3);
        }
    }

    public static void zza() throws GeneralSecurityException {
        zzgqs.zzd();
        zzgpy.zzd();
        zzgqg.zza(true);
        if (zzgmi.zzb()) {
            return;
        }
        zzgpq.zzd(true);
    }
}
