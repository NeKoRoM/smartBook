package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
public interface zzsn {
    int zza();

    int zzb(MediaCodec.BufferInfo bufferInfo);

    MediaFormat zzc();

    @Nullable
    ByteBuffer zzf(int i3);

    @Nullable
    ByteBuffer zzg(int i3);

    @RequiresApi
    void zzi();

    void zzj();

    void zzk(int i3, int i4, int i5, long j3, int i6);

    void zzl(int i3, int i4, zzhj zzhjVar, long j3, int i5);

    void zzm();

    void zzn(int i3, long j3);

    void zzo(int i3, boolean z2);

    @RequiresApi
    void zzp(Surface surface);

    void zzq(Bundle bundle);

    void zzr(int i3);

    boolean zzs(zzsm zzsmVar);
}
