package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class zzaml implements zzamm {
    private final List zza;
    private final zzadx[] zzb;
    private boolean zzc;
    private int zzd;
    private int zze;
    private long zzf = C16907C.TIME_UNSET;

    public zzaml(List list) {
        this.zza = list;
        this.zzb = new zzadx[list.size()];
    }

    private final boolean zzf(zzed zzedVar, int i3) {
        if (zzedVar.zzb() == 0) {
            return false;
        }
        if (zzedVar.zzm() != i3) {
            this.zzc = false;
        }
        this.zzd--;
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zza(zzed zzedVar) {
        if (this.zzc) {
            if (this.zzd != 2 || zzf(zzedVar, 32)) {
                if (this.zzd != 1 || zzf(zzedVar, 0)) {
                    int iZzd = zzedVar.zzd();
                    int iZzb = zzedVar.zzb();
                    for (zzadx zzadxVar : this.zzb) {
                        zzedVar.zzL(iZzd);
                        zzadxVar.zzq(zzedVar, iZzb);
                    }
                    this.zze += iZzb;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zzb(zzacu zzacuVar, zzaoa zzaoaVar) {
        for (int i3 = 0; i3 < this.zzb.length; i3++) {
            zzanx zzanxVar = (zzanx) this.zza.get(i3);
            zzaoaVar.zzc();
            zzadx zzadxVarZzw = zzacuVar.zzw(zzaoaVar.zza(), 3);
            zzab zzabVar = new zzab();
            zzabVar.zzL(zzaoaVar.zzb());
            zzabVar.zzZ(MimeTypes.APPLICATION_DVBSUBS);
            zzabVar.zzM(Collections.singletonList(zzanxVar.zzb));
            zzabVar.zzP(zzanxVar.zza);
            zzadxVarZzw.zzl(zzabVar.zzaf());
            this.zzb[i3] = zzadxVarZzw;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zzc(boolean z2) {
        if (this.zzc) {
            zzdb.zzf(this.zzf != C16907C.TIME_UNSET);
            for (zzadx zzadxVar : this.zzb) {
                zzadxVar.zzs(this.zzf, 1, this.zze, 0, null);
            }
            this.zzc = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zzd(long j3, int i3) {
        if ((i3 & 4) == 0) {
            return;
        }
        this.zzc = true;
        this.zzf = j3;
        this.zze = 0;
        this.zzd = 2;
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zze() {
        this.zzc = false;
        this.zzf = C16907C.TIME_UNSET;
    }
}
