package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes12.dex */
final class zzfvc extends zzftv {
    final /* synthetic */ zzfvd zza;
    private final zzfvi zzb;

    zzfvc(zzfvd zzfvdVar, zzfvi zzfviVar) {
        this.zza = zzfvdVar;
        this.zzb = zzfviVar;
    }

    @Override // com.google.android.gms.internal.ads.zzftw
    public final void zzb(Bundle bundle) {
        int i3 = bundle.getInt("statusCode", 8150);
        String string = bundle.getString("sessionToken");
        zzfvg zzfvgVarZzc = zzfvh.zzc();
        zzfvgVarZzc.zzb(i3);
        if (string != null) {
            zzfvgVarZzc.zza(string);
        }
        this.zzb.zza(zzfvgVarZzc.zzc());
        if (i3 == 8157) {
            this.zza.zza();
        }
    }
}
