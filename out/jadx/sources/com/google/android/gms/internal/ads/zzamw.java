package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes10.dex */
public final class zzamw implements zzamm {
    private zzadx zzb;
    private boolean zzc;
    private int zze;
    private int zzf;
    private final zzed zza = new zzed(10);
    private long zzd = C16907C.TIME_UNSET;

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zza(zzed zzedVar) {
        zzdb.zzb(this.zzb);
        if (this.zzc) {
            int iZzb = zzedVar.zzb();
            int i3 = this.zzf;
            if (i3 < 10) {
                int iMin = Math.min(iZzb, 10 - i3);
                System.arraycopy(zzedVar.zzN(), zzedVar.zzd(), this.zza.zzN(), this.zzf, iMin);
                if (this.zzf + iMin == 10) {
                    this.zza.zzL(0);
                    if (this.zza.zzm() != 73 || this.zza.zzm() != 68 || this.zza.zzm() != 51) {
                        zzdt.zzf("Id3Reader", "Discarding invalid ID3 tag");
                        this.zzc = false;
                        return;
                    } else {
                        this.zza.zzM(3);
                        this.zze = this.zza.zzl() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iZzb, this.zze - this.zzf);
            this.zzb.zzq(zzedVar, iMin2);
            this.zzf += iMin2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zzb(zzacu zzacuVar, zzaoa zzaoaVar) {
        zzaoaVar.zzc();
        zzadx zzadxVarZzw = zzacuVar.zzw(zzaoaVar.zza(), 5);
        this.zzb = zzadxVarZzw;
        zzab zzabVar = new zzab();
        zzabVar.zzL(zzaoaVar.zzb());
        zzabVar.zzZ(MimeTypes.APPLICATION_ID3);
        zzadxVarZzw.zzl(zzabVar.zzaf());
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zzc(boolean z2) {
        int i3;
        zzdb.zzb(this.zzb);
        if (this.zzc && (i3 = this.zze) != 0 && this.zzf == i3) {
            zzdb.zzf(this.zzd != C16907C.TIME_UNSET);
            this.zzb.zzs(this.zzd, 1, this.zze, 0, null);
            this.zzc = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zzd(long j3, int i3) {
        if ((i3 & 4) == 0) {
            return;
        }
        this.zzc = true;
        this.zzd = j3;
        this.zze = 0;
        this.zzf = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zze() {
        this.zzc = false;
        this.zzd = C16907C.TIME_UNSET;
    }
}
