package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes6.dex */
final class zzcl extends zzbh {
    private final zzco zza;

    zzcl(zzco zzcoVar, int i3) {
        super(zzcoVar.size(), i3);
        this.zza = zzcoVar;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbh
    protected final Object zza(int i3) {
        return this.zza.get(i3);
    }
}
