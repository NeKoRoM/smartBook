package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
final class zzgzv {
    zzgzv() {
    }

    public static final List zza(Object obj, long j3) {
        zzgzj zzgzjVar = (zzgzj) zzhbu.zzh(obj, j3);
        if (zzgzjVar.zzc()) {
            return zzgzjVar;
        }
        int size = zzgzjVar.size();
        zzgzj zzgzjVarZzf = zzgzjVar.zzf(size == 0 ? 10 : size + size);
        zzhbu.zzv(obj, j3, zzgzjVarZzf);
        return zzgzjVarZzf;
    }
}
