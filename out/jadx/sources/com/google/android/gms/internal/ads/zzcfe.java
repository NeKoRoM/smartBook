package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.webkit.JsResult;

/* JADX INFO: loaded from: classes7.dex */
final class zzcfe implements DialogInterface.OnClickListener {
    final /* synthetic */ JsResult zza;

    zzcfe(JsResult jsResult) {
        this.zza = jsResult;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i3) {
        this.zza.confirm();
    }
}
