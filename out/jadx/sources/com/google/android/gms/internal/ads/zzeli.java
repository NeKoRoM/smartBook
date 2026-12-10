package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes8.dex */
public final class zzeli {
    private final zzdgn zza;

    public zzeli(zzdgn zzdgnVar) {
        this.zza = zzdgnVar;
    }

    public final /* bridge */ /* synthetic */ Object zza(zzfff zzfffVar, zzfet zzfetVar, View view, zzele zzeleVar) {
        zzelg zzelgVar = new zzelg(this, new zzdgv() { // from class: com.google.android.gms.internal.ads.zzelf
            @Override // com.google.android.gms.internal.ads.zzdgv
            public final void zza(boolean z2, Context context, zzcwz zzcwzVar) {
            }
        });
        zzdfk zzdfkVarZze = this.zza.zze(new zzcsg(zzfffVar, zzfetVar, null), zzelgVar);
        zzeleVar.zzd(new zzelh(this, zzdfkVarZze));
        return zzdfkVarZze.zzg();
    }
}
