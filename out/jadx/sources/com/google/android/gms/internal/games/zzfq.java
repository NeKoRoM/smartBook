package com.google.android.gms.internal.games;

import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class zzfq {
    public int zzb;
    public int zzc = -1;
    public int zzd = 0;
    public int zze = 0;
    public int zzf = 0;
    public int zzg = 0;

    @Nullable
    public IBinder zza = null;

    public zzfq(int i3, @Nullable IBinder iBinder) {
        this.zzb = i3;
    }

    public final Bundle zza() {
        Bundle bundle = new Bundle();
        bundle.putInt("popupLocationInfo.gravity", this.zzb);
        bundle.putInt("popupLocationInfo.displayId", this.zzc);
        bundle.putInt("popupLocationInfo.left", this.zzd);
        bundle.putInt("popupLocationInfo.top", this.zze);
        bundle.putInt("popupLocationInfo.right", this.zzf);
        bundle.putInt("popupLocationInfo.bottom", this.zzg);
        return bundle;
    }
}
