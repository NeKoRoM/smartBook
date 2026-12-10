package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes14.dex */
final class zzkm implements zzhm {
    static final zzhm zza = new zzkm();

    private zzkm() {
    }

    @Override // com.google.android.gms.internal.play_billing.zzhm
    public final boolean zza(int i3) {
        zzkn zzknVar;
        if (i3 == 0) {
            zzknVar = zzkn.BROADCAST_ACTION_UNSPECIFIED;
        } else if (i3 == 1) {
            zzknVar = zzkn.PURCHASES_UPDATED_ACTION;
        } else if (i3 != 2) {
            zzknVar = i3 != 3 ? null : zzkn.ALTERNATIVE_BILLING_ACTION;
        } else {
            zzknVar = zzkn.LOCAL_PURCHASES_UPDATED_ACTION;
        }
        return zzknVar != null;
    }
}
