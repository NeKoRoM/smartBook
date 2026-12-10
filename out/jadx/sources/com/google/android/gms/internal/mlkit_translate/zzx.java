package com.google.android.gms.internal.mlkit_translate;

import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public final class zzx extends zzn {
    public zzx() {
        super(4);
    }

    public final zzx zzc(Object obj) {
        obj.getClass();
        super.zza(obj);
        return this;
    }

    public final zzy zzd() {
        int i3 = this.zzb;
        if (i3 == 0) {
            return zzah.zza;
        }
        if (i3 == 1) {
            Object obj = this.zza[0];
            Objects.requireNonNull(obj);
            return new zzaj(obj);
        }
        zzy zzyVarZzl = zzy.zzl(i3, this.zza);
        this.zzb = zzyVarZzl.size();
        this.zzc = true;
        return zzyVarZzl;
    }
}
