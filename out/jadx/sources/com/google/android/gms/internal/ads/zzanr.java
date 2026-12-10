package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;

/* JADX INFO: loaded from: classes14.dex */
final class zzanr implements zzacb {
    private final zzek zza;
    private final zzed zzb = new zzed();
    private final int zzc;

    public zzanr(int i3, zzek zzekVar, int i4) {
        this.zzc = i3;
        this.zza = zzekVar;
    }

    @Override // com.google.android.gms.internal.ads.zzacb
    public final zzaca zza(zzacs zzacsVar, long j3) throws IOException {
        int iZza;
        int iZza2;
        long jZzf = zzacsVar.zzf();
        int iMin = (int) Math.min(112800L, zzacsVar.zzd() - jZzf);
        this.zzb.zzI(iMin);
        zzacsVar.zzh(this.zzb.zzN(), 0, iMin);
        zzed zzedVar = this.zzb;
        int iZze = zzedVar.zze();
        long j4 = -1;
        long j5 = -9223372036854775807L;
        long j6 = -1;
        while (zzedVar.zzb() >= 188 && (iZza2 = (iZza = zzaoc.zza(zzedVar.zzN(), zzedVar.zzd(), iZze)) + 188) <= iZze) {
            long jZzb = zzaoc.zzb(zzedVar, iZza, this.zzc);
            if (jZzb != C16907C.TIME_UNSET) {
                long jZzb2 = this.zza.zzb(jZzb);
                if (jZzb2 <= j3) {
                    j6 = iZza;
                    if (100000 + jZzb2 <= j3) {
                        j5 = jZzb2;
                    }
                } else if (j5 == C16907C.TIME_UNSET) {
                    return zzaca.zzd(jZzb2, jZzf);
                }
                return zzaca.zze(jZzf + j6);
            }
            zzedVar.zzL(iZza2);
            j4 = iZza2;
        }
        return j5 != C16907C.TIME_UNSET ? zzaca.zzf(j5, jZzf + j4) : zzaca.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzacb
    public final void zzb() {
        byte[] bArr = zzen.zzf;
        int length = bArr.length;
        this.zzb.zzJ(bArr, 0);
    }
}
