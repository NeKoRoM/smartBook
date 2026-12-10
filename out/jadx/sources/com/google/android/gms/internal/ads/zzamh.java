package com.google.android.gms.internal.ads;

import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzamh implements zzacr {
    private final zzami zza;
    private final zzed zzb;
    private final zzed zzc;
    private final zzec zzd;
    private zzacu zze;
    private long zzf;
    private long zzg;
    private boolean zzh;
    private boolean zzi;

    public zzamh() {
        throw null;
    }

    public zzamh(int i3) {
        this.zza = new zzami(true, null, 0);
        this.zzb = new zzed(C13781a.f101803n);
        this.zzg = -1L;
        zzed zzedVar = new zzed(10);
        this.zzc = zzedVar;
        byte[] bArrZzN = zzedVar.zzN();
        this.zzd = new zzec(bArrZzN, bArrZzN.length);
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final int zzb(zzacs zzacsVar, zzadn zzadnVar) throws IOException {
        zzdb.zzb(this.zze);
        int iZza = zzacsVar.zza(this.zzb.zzN(), 0, C13781a.f101803n);
        if (!this.zzi) {
            this.zze.zzO(new zzadp(C16907C.TIME_UNSET, 0L));
            this.zzi = true;
        }
        if (iZza == -1) {
            return -1;
        }
        this.zzb.zzL(0);
        this.zzb.zzK(iZza);
        if (!this.zzh) {
            this.zza.zzd(this.zzf, 4);
            this.zzh = true;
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
        this.zze = zzacuVar;
        this.zza.zzb(zzacuVar, new zzaoa(Integer.MIN_VALUE, 0, 1));
        zzacuVar.zzD();
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final void zzf(long j3, long j4) {
        this.zzh = false;
        this.zza.zze();
        this.zzf = j4;
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final boolean zzi(zzacs zzacsVar) throws IOException {
        int i3 = 0;
        while (true) {
            zzacg zzacgVar = (zzacg) zzacsVar;
            zzacgVar.zzm(this.zzc.zzN(), 0, 10, false);
            this.zzc.zzL(0);
            if (this.zzc.zzo() != 4801587) {
                break;
            }
            this.zzc.zzM(3);
            int iZzl = this.zzc.zzl();
            i3 += iZzl + 10;
            zzacgVar.zzl(iZzl, false);
        }
        zzacsVar.zzj();
        zzacg zzacgVar2 = (zzacg) zzacsVar;
        zzacgVar2.zzl(i3, false);
        if (this.zzg == -1) {
            this.zzg = i3;
        }
        int i4 = i3;
        int i5 = 0;
        int i6 = 0;
        do {
            zzacgVar2.zzm(this.zzc.zzN(), 0, 2, false);
            this.zzc.zzL(0);
            if (zzami.zzf(this.zzc.zzq())) {
                i5++;
                if (i5 >= 4 && i6 > 188) {
                    return true;
                }
                zzacgVar2.zzm(this.zzc.zzN(), 0, 4, false);
                this.zzd.zzl(14);
                int iZzd = this.zzd.zzd(13);
                if (iZzd <= 6) {
                    i4++;
                    zzacsVar.zzj();
                    zzacgVar2.zzl(i4, false);
                } else {
                    zzacgVar2.zzl(iZzd - 6, false);
                    i6 += iZzd;
                }
            } else {
                i4++;
                zzacsVar.zzj();
                zzacgVar2.zzl(i4, false);
            }
            i5 = 0;
            i6 = 0;
        } while (i4 - i3 < 8192);
        return false;
    }
}
