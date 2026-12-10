package com.google.android.gms.internal.ads;

import androidx.annotation.CallSuper;
import com.google.android.gms.drive.DriveFile;

/* JADX INFO: loaded from: classes11.dex */
public class zzhg {
    private int zza;

    public final void zza(int i3) {
        this.zza |= DriveFile.MODE_WRITE_ONLY;
    }

    @CallSuper
    public void zzb() {
        this.zza = 0;
    }

    public final void zzc(int i3) {
        this.zza = i3;
    }

    protected final boolean zzd(int i3) {
        return (this.zza & i3) == i3;
    }

    public final boolean zze() {
        return zzd(DriveFile.MODE_READ_ONLY);
    }

    public final boolean zzf() {
        return zzd(4);
    }

    public final boolean zzg() {
        return zzd(1);
    }

    public final boolean zzh() {
        return zzd(DriveFile.MODE_WRITE_ONLY);
    }

    public final boolean zzi() {
        return zzd(67108864);
    }
}
