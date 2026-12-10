package com.google.android.gms.internal.mlkit_language_id;

/* JADX INFO: loaded from: classes8.dex */
public enum zzht implements zzaj {
    TYPE_UNKNOWN(0),
    TYPE_THIN(1),
    TYPE_THICK(2),
    TYPE_GMV(3);

    private final int zzf;

    zzht(int i3) {
        this.zzf = i3;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzaj
    public final int zza() {
        return this.zzf;
    }
}
