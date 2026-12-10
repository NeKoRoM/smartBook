package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes7.dex */
final class zzfzm extends zzfxo {
    private final zzfzo zza;

    zzfzm(zzfzo zzfzoVar, int i3) {
        super(zzfzoVar.size(), i3);
        this.zza = zzfzoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    protected final Object zza(int i3) {
        return this.zza.get(i3);
    }
}
