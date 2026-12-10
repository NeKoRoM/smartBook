package com.google.android.gms.internal.mlkit_translate;

/* JADX INFO: loaded from: classes3.dex */
public enum zzpa implements zzbq {
    SOURCE_UNKNOWN(0),
    APP_ASSET(1),
    LOCAL(2),
    CLOUD(3),
    SDK_BUILT_IN(4),
    URI(5);

    private final int zzh;

    zzpa(int i3) {
        this.zzh = i3;
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzbq
    public final int zza() {
        return this.zzh;
    }
}
