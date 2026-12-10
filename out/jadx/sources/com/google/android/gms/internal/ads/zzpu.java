package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public interface zzpu {
    boolean zzA(zzad zzadVar);

    int zza(zzad zzadVar);

    long zzb(boolean z2);

    zzbj zzc();

    zzoz zzd(zzad zzadVar);

    void zze(zzad zzadVar, int i3, @Nullable int[] iArr) throws zzpp;

    void zzf();

    void zzg();

    void zzh();

    void zzi();

    void zzj() throws zzpt;

    void zzk();

    void zzl();

    void zzm(zzg zzgVar);

    void zzn(int i3);

    void zzo(zzh zzhVar);

    void zzp(zzdc zzdcVar);

    void zzq(zzpr zzprVar);

    @RequiresApi
    void zzr(int i3, int i4);

    void zzs(zzbj zzbjVar);

    void zzt(@Nullable zzoj zzojVar);

    @RequiresApi
    void zzu(@Nullable AudioDeviceInfo audioDeviceInfo);

    void zzv(boolean z2);

    void zzw(float f3);

    boolean zzx(ByteBuffer byteBuffer, long j3, int i3) throws zzpt, zzpq;

    boolean zzy();

    boolean zzz();
}
