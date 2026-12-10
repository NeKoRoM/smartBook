package com.google.android.gms.internal.ads;

import android.media.AudioAttributes;

/* JADX INFO: loaded from: classes4.dex */
public final class zze {
    public final AudioAttributes zza;

    /* synthetic */ zze(zzg zzgVar, zzf zzfVar) {
        AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(0).setFlags(0).setUsage(1);
        int i3 = zzen.zza;
        if (i3 >= 29) {
            zzc.zza(usage, 1);
        }
        if (i3 >= 32) {
            zzd.zza(usage, 0);
        }
        this.zza = usage.build();
    }
}
