package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
public final class zzacm implements zzadx {
    private final byte[] zza = new byte[4096];

    @Override // com.google.android.gms.internal.ads.zzadx
    public final /* synthetic */ int zzf(zzn zznVar, int i3, boolean z2) {
        return zzadv.zza(this, zznVar, i3, z2);
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final int zzg(zzn zznVar, int i3, boolean z2, int i4) throws IOException {
        int iZza = zznVar.zza(this.zza, 0, Math.min(4096, i3));
        if (iZza != -1) {
            return iZza;
        }
        if (z2) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final void zzl(zzad zzadVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final /* synthetic */ void zzq(zzed zzedVar, int i3) {
        zzadv.zzb(this, zzedVar, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final void zzr(zzed zzedVar, int i3, int i4) {
        zzedVar.zzM(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final void zzs(long j3, int i3, int i4, int i5, @Nullable zzadw zzadwVar) {
    }
}
