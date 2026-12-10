package com.google.android.gms.internal.ads;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes11.dex */
final class zzbsg implements DialogInterface.OnClickListener {
    final /* synthetic */ zzbsh zza;

    zzbsg(zzbsh zzbshVar) {
        this.zza = zzbshVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i3) {
        this.zza.zzh("User canceled the download.");
    }
}
