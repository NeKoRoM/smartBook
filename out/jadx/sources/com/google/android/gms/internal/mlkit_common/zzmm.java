package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: loaded from: classes11.dex */
public enum zzmm implements zzba {
    UNKNOWN(0),
    TRANSLATE(1);

    private final int zzd;

    zzmm(int i3) {
        this.zzd = i3;
    }

    public static zzmm zzb(int i3) {
        for (zzmm zzmmVar : values()) {
            if (zzmmVar.zzd == i3) {
                return zzmmVar;
            }
        }
        return UNKNOWN;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzba
    public final int zza() {
        return this.zzd;
    }
}
