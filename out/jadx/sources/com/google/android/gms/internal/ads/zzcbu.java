package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class zzcbu {
    private final Context zza;
    private final zzccf zzb;
    private final ViewGroup zzc;
    private zzcbt zzd;

    public zzcbu(Context context, ViewGroup viewGroup, zzcfk zzcfkVar) {
        this.zza = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.zzc = viewGroup;
        this.zzb = zzcfkVar;
        this.zzd = null;
    }

    public final zzcbt zza() {
        return this.zzd;
    }

    @Nullable
    public final Integer zzb() {
        zzcbt zzcbtVar = this.zzd;
        if (zzcbtVar != null) {
            return zzcbtVar.zzl();
        }
        return null;
    }

    public final void zzc(int i3, int i4, int i5, int i6) {
        Preconditions.checkMainThread("The underlay may only be modified from the UI thread.");
        zzcbt zzcbtVar = this.zzd;
        if (zzcbtVar != null) {
            zzcbtVar.zzF(i3, i4, i5, i6);
        }
    }

    public final void zzd(int i3, int i4, int i5, int i6, int i7, boolean z2, zzcce zzcceVar) {
        if (this.zzd != null) {
            return;
        }
        zzbcu.zza(this.zzb.zzm().zza(), this.zzb.zzk(), "vpr2");
        Context context = this.zza;
        zzccf zzccfVar = this.zzb;
        zzcbt zzcbtVar = new zzcbt(context, zzccfVar, i7, z2, zzccfVar.zzm().zza(), zzcceVar);
        this.zzd = zzcbtVar;
        this.zzc.addView(zzcbtVar, 0, new ViewGroup.LayoutParams(-1, -1));
        this.zzd.zzF(i3, i4, i5, i6);
        this.zzb.zzz(false);
    }

    public final void zze() {
        Preconditions.checkMainThread("onDestroy must be called from the UI thread.");
        zzcbt zzcbtVar = this.zzd;
        if (zzcbtVar != null) {
            zzcbtVar.zzo();
            this.zzc.removeView(this.zzd);
            this.zzd = null;
        }
    }

    public final void zzf() {
        Preconditions.checkMainThread("onPause must be called from the UI thread.");
        zzcbt zzcbtVar = this.zzd;
        if (zzcbtVar != null) {
            zzcbtVar.zzu();
        }
    }

    public final void zzg(int i3) {
        zzcbt zzcbtVar = this.zzd;
        if (zzcbtVar != null) {
            zzcbtVar.zzC(i3);
        }
    }
}
