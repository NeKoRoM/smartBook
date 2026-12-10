package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public final class zzads implements zzacr {
    private final int zza;
    private final int zzb;
    private final String zzc;
    private int zzd;
    private int zze;
    private zzacu zzf;
    private zzadx zzg;

    public zzads(int i3, int i4, String str) {
        this.zza = i3;
        this.zzb = i4;
        this.zzc = str;
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final int zzb(zzacs zzacsVar, zzadn zzadnVar) throws IOException {
        int i3 = this.zze;
        if (i3 != 1) {
            if (i3 == 2) {
                return -1;
            }
            throw new IllegalStateException();
        }
        zzadx zzadxVar = this.zzg;
        zzadxVar.getClass();
        int iZzf = zzadxVar.zzf(zzacsVar, 1024, true);
        if (iZzf == -1) {
            this.zze = 2;
            this.zzg.zzs(0L, 1, this.zzd, 0, null);
            this.zzd = 0;
        } else {
            this.zzd += iZzf;
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final /* synthetic */ zzacr zzc() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final /* synthetic */ List zzd() {
        return zzfzo.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final void zze(zzacu zzacuVar) {
        this.zzf = zzacuVar;
        zzadx zzadxVarZzw = zzacuVar.zzw(1024, 4);
        this.zzg = zzadxVarZzw;
        zzab zzabVar = new zzab();
        zzabVar.zzZ(this.zzc);
        zzadxVarZzw.zzl(zzabVar.zzaf());
        this.zzf.zzD();
        this.zzf.zzO(new zzadt(C16907C.TIME_UNSET));
        this.zze = 1;
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final void zzf(long j3, long j4) {
        if (j3 == 0 || this.zze == 1) {
            this.zze = 1;
            this.zzd = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final boolean zzi(zzacs zzacsVar) throws IOException {
        zzdb.zzf((this.zza == -1 || this.zzb == -1) ? false : true);
        zzed zzedVar = new zzed(this.zzb);
        ((zzacg) zzacsVar).zzm(zzedVar.zzN(), 0, this.zzb, false);
        return zzedVar.zzq() == this.zza;
    }
}
