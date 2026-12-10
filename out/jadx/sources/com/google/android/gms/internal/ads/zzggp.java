package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzggp {
    public static zzggj zza(byte[] bArr) throws GeneralSecurityException {
        try {
            zzgue zzgueVarZzf = zzgue.zzf(bArr, zzgyh.zza());
            zzgnz zzgnzVarZzc = zzgnz.zzc();
            zzgox zzgoxVarZza = zzgox.zza(zzgueVarZzf);
            return !zzgnzVarZzc.zzk(zzgoxVarZza) ? new zzgna(zzgoxVarZza) : zzgnzVarZzc.zzb(zzgoxVarZza);
        } catch (IOException e3) {
            throw new GeneralSecurityException("Failed to parse proto", e3);
        }
    }

    public static byte[] zzb(zzggj zzggjVar) throws GeneralSecurityException {
        return ((zzgox) zzgnz.zzc().zze(zzggjVar, zzgox.class)).zzc().zzaV();
    }
}
