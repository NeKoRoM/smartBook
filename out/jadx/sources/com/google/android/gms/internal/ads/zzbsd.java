package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
final class zzbsd implements View.OnClickListener {
    final /* synthetic */ zzbse zza;

    zzbsd(zzbse zzbseVar) {
        this.zza = zzbseVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.zza.zza(true);
    }
}
