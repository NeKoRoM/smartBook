package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.List;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes14.dex */
public final class zzamf implements zzacr {
    private final zzamg zza = new zzamg(null, 0);
    private final zzed zzb = new zzed(Http2.INITIAL_MAX_FRAME_SIZE);
    private boolean zzc;

    @Override // com.google.android.gms.internal.ads.zzacr
    public final int zzb(zzacs zzacsVar, zzadn zzadnVar) throws IOException {
        int iZza = zzacsVar.zza(this.zzb.zzN(), 0, Http2.INITIAL_MAX_FRAME_SIZE);
        if (iZza == -1) {
            return -1;
        }
        this.zzb.zzL(0);
        this.zzb.zzK(iZza);
        if (!this.zzc) {
            this.zza.zzd(0L, 4);
            this.zzc = true;
        }
        this.zza.zza(this.zzb);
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
        this.zza.zzb(zzacuVar, new zzaoa(Integer.MIN_VALUE, 0, 1));
        zzacuVar.zzD();
        zzacuVar.zzO(new zzadp(C16907C.TIME_UNSET, 0L));
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final void zzf(long j3, long j4) {
        this.zzc = false;
        this.zza.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final boolean zzi(zzacs zzacsVar) throws IOException {
        int i3;
        boolean z2 = true;
        zzed zzedVar = new zzed(10);
        int i4 = 0;
        while (true) {
            zzacg zzacgVar = (zzacg) zzacsVar;
            zzacgVar.zzm(zzedVar.zzN(), 0, 10, false);
            zzedVar.zzL(0);
            if (zzedVar.zzo() != 4801587) {
                break;
            }
            zzedVar.zzM(3);
            int iZzl = zzedVar.zzl();
            i4 += iZzl + 10;
            zzacgVar.zzl(iZzl, false);
            z2 = true;
        }
        zzacsVar.zzj();
        zzacg zzacgVar2 = (zzacg) zzacsVar;
        zzacgVar2.zzl(i4, false);
        int i5 = i4;
        while (true) {
            int i6 = 0;
            while (true) {
                int i7 = 7;
                zzacgVar2.zzm(zzedVar.zzN(), 0, 7, false);
                zzedVar.zzL(0);
                int iZzq = zzedVar.zzq();
                if (iZzq == 44096 || iZzq == 44097) {
                    i6 += z2 ? 1 : 0;
                    if (i6 >= 4) {
                        return z2;
                    }
                    byte[] bArrZzN = zzedVar.zzN();
                    int i8 = zzabu.zza;
                    if (bArrZzN.length < 7) {
                        i3 = -1;
                    } else {
                        int i9 = (bArrZzN[3] & 255) | ((bArrZzN[2] & 255) << 8);
                        if (i9 == 65535) {
                            i9 = ((bArrZzN[4] & 255) << 16) | ((bArrZzN[5] & 255) << 8) | (bArrZzN[6] & 255);
                        } else {
                            i7 = 4;
                        }
                        if (iZzq == 44097) {
                            i7 += 2;
                        }
                        i3 = i9 + i7;
                    }
                    if (i3 == -1) {
                        return false;
                    }
                    zzacgVar2.zzl(i3 - 7, false);
                    z2 = true;
                }
            }
            zzacsVar.zzj();
            i5 += z2 ? 1 : 0;
            if (i5 - i4 >= 8192) {
                return false;
            }
            zzacgVar2.zzl(i5, false);
        }
    }
}
