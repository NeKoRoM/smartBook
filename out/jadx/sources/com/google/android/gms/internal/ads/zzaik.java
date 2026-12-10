package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;

/* JADX INFO: loaded from: classes10.dex */
final class zzaik implements zzaig {
    private final zzed zza;
    private final int zzb;
    private final int zzc;
    private int zzd;
    private int zze;

    public zzaik(zzet zzetVar) {
        zzed zzedVar = zzetVar.zza;
        this.zza = zzedVar;
        zzedVar.zzL(12);
        this.zzc = zzedVar.zzp() & 255;
        this.zzb = zzedVar.zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzaig
    public final int zza() {
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzaig
    public final int zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzaig
    public final int zzc() {
        int i3 = this.zzc;
        if (i3 == 8) {
            return this.zza.zzm();
        }
        if (i3 == 16) {
            return this.zza.zzq();
        }
        int i4 = this.zzd;
        this.zzd = i4 + 1;
        if (i4 % 2 != 0) {
            return this.zze & 15;
        }
        int iZzm = this.zza.zzm();
        this.zze = iZzm;
        return (iZzm & PsExtractor.VIDEO_STREAM_MASK) >> 4;
    }
}
