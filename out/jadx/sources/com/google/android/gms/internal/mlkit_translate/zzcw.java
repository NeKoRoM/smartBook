package com.google.android.gms.internal.mlkit_translate;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public final class zzcw {
    public static zzcb zza(zzda zzdaVar) throws zzcf {
        boolean z2;
        try {
            try {
                zzdaVar.zzn();
                z2 = false;
                try {
                    return (zzcb) zzcy.zza.zza(zzdaVar);
                } catch (EOFException e3) {
                    e = e3;
                    if (z2) {
                        return zzcd.zza;
                    }
                    throw new zzci(e);
                }
            } catch (EOFException e4) {
                e = e4;
                z2 = true;
            }
        } catch (zzdd e5) {
            throw new zzci(e5);
        } catch (IOException e6) {
            throw new zzcc(e6);
        } catch (NumberFormatException e7) {
            throw new zzci(e7);
        }
    }
}
