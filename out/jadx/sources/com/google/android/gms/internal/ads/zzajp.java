package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPageHeader;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class zzajp {
    private final zzajq zza = new zzajq();
    private final zzed zzb = new zzed(new byte[OggPageHeader.MAX_PAGE_PAYLOAD], 0);
    private int zzc = -1;
    private int zzd;
    private boolean zze;

    zzajp() {
    }

    private final int zzf(int i3) {
        int i4;
        int i5 = 0;
        this.zzd = 0;
        do {
            int i6 = this.zzd;
            int i7 = i3 + i6;
            zzajq zzajqVar = this.zza;
            if (i7 >= zzajqVar.zzc) {
                break;
            }
            this.zzd = i6 + 1;
            i4 = zzajqVar.zzf[i7];
            i5 += i4;
        } while (i4 == 255);
        return i5;
    }

    public final zzed zza() {
        return this.zzb;
    }

    public final zzajq zzb() {
        return this.zza;
    }

    public final void zzc() {
        this.zza.zza();
        this.zzb.zzI(0);
        this.zzc = -1;
        this.zze = false;
    }

    public final void zzd() {
        zzed zzedVar = this.zzb;
        if (zzedVar.zzN().length == 65025) {
            return;
        }
        zzedVar.zzJ(Arrays.copyOf(zzedVar.zzN(), Math.max(OggPageHeader.MAX_PAGE_PAYLOAD, zzedVar.zze())), this.zzb.zze());
    }

    public final boolean zze(zzacs zzacsVar) throws IOException {
        if (this.zze) {
            this.zze = false;
            this.zzb.zzI(0);
        }
        while (true) {
            if (this.zze) {
                return true;
            }
            int i3 = this.zzc;
            if (i3 < 0) {
                if (!this.zza.zzc(zzacsVar, -1L) || !this.zza.zzb(zzacsVar, true)) {
                    return false;
                }
                zzajq zzajqVar = this.zza;
                int iZzf = zzajqVar.zzd;
                if ((zzajqVar.zza & 1) == 1 && this.zzb.zze() == 0) {
                    iZzf += zzf(0);
                    i3 = this.zzd;
                } else {
                    i3 = 0;
                }
                if (!zzacv.zze(zzacsVar, iZzf)) {
                    return false;
                }
                this.zzc = i3;
            }
            int iZzf2 = zzf(i3);
            int i4 = this.zzc + this.zzd;
            if (iZzf2 > 0) {
                zzed zzedVar = this.zzb;
                zzedVar.zzF(zzedVar.zze() + iZzf2);
                zzed zzedVar2 = this.zzb;
                if (!zzacv.zzd(zzacsVar, zzedVar2.zzN(), zzedVar2.zze(), iZzf2)) {
                    return false;
                }
                zzed zzedVar3 = this.zzb;
                zzedVar3.zzK(zzedVar3.zze() + iZzf2);
                this.zze = this.zza.zzf[i4 + (-1)] != 255;
            }
            if (i4 == this.zza.zzc) {
                i4 = -1;
            }
            this.zzc = i4;
        }
    }
}
