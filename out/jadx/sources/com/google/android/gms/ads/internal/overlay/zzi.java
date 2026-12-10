package com.google.android.gms.ads.internal.overlay;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.ads.zzcfk;

/* JADX INFO: loaded from: classes7.dex */
@VisibleForTesting
public final class zzi {
    public final int zza;
    public final ViewGroup.LayoutParams zzb;
    public final ViewGroup zzc;
    public final Context zzd;

    public zzi(zzcfk zzcfkVar) throws zzg {
        this.zzb = zzcfkVar.getLayoutParams();
        ViewParent parent = zzcfkVar.getParent();
        this.zzd = zzcfkVar.zzE();
        if (parent == null || !(parent instanceof ViewGroup)) {
            throw new zzg("Could not get the parent of the WebView for an overlay.");
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        this.zzc = viewGroup;
        this.zza = viewGroup.indexOfChild(zzcfkVar.zzF());
        viewGroup.removeView(zzcfkVar.zzF());
        zzcfkVar.zzaq(true);
    }
}
