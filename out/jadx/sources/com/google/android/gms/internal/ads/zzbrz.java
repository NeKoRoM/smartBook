package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.content.Intent;

/* JADX INFO: loaded from: classes6.dex */
final class zzbrz implements DialogInterface.OnClickListener {
    final /* synthetic */ zzbsb zza;

    zzbrz(zzbsb zzbsbVar) {
        this.zza = zzbsbVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i3) {
        zzbsb zzbsbVar = this.zza;
        Intent intentZzb = zzbsbVar.zzb();
        com.google.android.gms.ads.internal.zzv.zzq();
        com.google.android.gms.ads.internal.util.zzs.zzT(zzbsbVar.zzb, intentZzb);
    }
}
