package com.google.android.gms.internal.mlkit_translate;

import java.io.IOException;
import java.io.StringReader;

/* JADX INFO: loaded from: classes7.dex */
public final class zzcg {
    public static zzcb zza(zzda zzdaVar) throws zzcc, zzci {
        zzcj zzcjVarZzb = zzdaVar.zzb();
        if (zzcjVarZzb == zzcj.LEGACY_STRICT) {
            zzdaVar.zzk(zzcj.LENIENT);
        }
        try {
            try {
                zzcb zzcbVarZza = zzcw.zza(zzdaVar);
                zzdaVar.zzk(zzcjVarZzb);
                return zzcbVarZza;
            } catch (OutOfMemoryError e3) {
                throw new zzcf("Failed parsing JSON source: " + zzdaVar.toString() + " to Json", e3);
            } catch (StackOverflowError e4) {
                throw new zzcf("Failed parsing JSON source: " + zzdaVar.toString() + " to Json", e4);
            }
        } catch (Throwable th) {
            zzdaVar.zzk(zzcjVarZzb);
            throw th;
        }
    }

    public static zzcb zzb(String str) throws zzci {
        try {
            zzda zzdaVar = new zzda(new StringReader(str));
            zzcb zzcbVarZza = zza(zzdaVar);
            if (!(zzcbVarZza instanceof zzcd) && zzdaVar.zzn() != 10) {
                throw new zzci("Did not consume the entire document.");
            }
            return zzcbVarZza;
        } catch (zzdd e3) {
            throw new zzci(e3);
        } catch (IOException e4) {
            throw new zzcc(e4);
        } catch (NumberFormatException e5) {
            throw new zzci(e5);
        }
    }
}
