package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class zzakv {
    private final zzed zza = new zzed();
    private final int[] zzb = new int[256];
    private boolean zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static /* bridge */ /* synthetic */ void zzb(zzakv zzakvVar, zzed zzedVar, int i3) {
        int iZzo;
        if (i3 < 4) {
            return;
        }
        zzedVar.zzM(3);
        int i4 = i3 - 4;
        if ((zzedVar.zzm() & 128) != 0) {
            if (i4 < 7 || (iZzo = zzedVar.zzo()) < 4) {
                return;
            }
            zzakvVar.zzh = zzedVar.zzq();
            zzakvVar.zzi = zzedVar.zzq();
            zzakvVar.zza.zzI(iZzo - 4);
            i4 = i3 - 11;
        }
        zzed zzedVar2 = zzakvVar.zza;
        int iZzd = zzedVar2.zzd();
        int iZze = zzedVar2.zze();
        if (iZzd >= iZze || i4 <= 0) {
            return;
        }
        int iMin = Math.min(i4, iZze - iZzd);
        zzedVar.zzH(zzedVar2.zzN(), iZzd, iMin);
        zzakvVar.zza.zzL(iZzd + iMin);
    }

    static /* bridge */ /* synthetic */ void zzc(zzakv zzakvVar, zzed zzedVar, int i3) {
        if (i3 < 19) {
            return;
        }
        zzakvVar.zzd = zzedVar.zzq();
        zzakvVar.zze = zzedVar.zzq();
        zzedVar.zzM(11);
        zzakvVar.zzf = zzedVar.zzq();
        zzakvVar.zzg = zzedVar.zzq();
    }

    static /* bridge */ /* synthetic */ void zzd(zzakv zzakvVar, zzed zzedVar, int i3) {
        if (i3 % 5 != 2) {
            return;
        }
        zzedVar.zzM(2);
        int i4 = 0;
        Arrays.fill(zzakvVar.zzb, 0);
        int i5 = i3 / 5;
        int i6 = 0;
        while (i6 < i5) {
            int iZzm = zzedVar.zzm();
            int iZzm2 = zzedVar.zzm();
            int iZzm3 = zzedVar.zzm();
            int iZzm4 = zzedVar.zzm();
            int iZzm5 = zzedVar.zzm();
            double d3 = iZzm2;
            int[] iArr = zzakvVar.zzb;
            double d4 = iZzm3 - 128;
            int iMax = Math.max(i4, Math.min((int) ((1.402d * d4) + d3), 255)) << 16;
            double d5 = iZzm4 - 128;
            iArr[iZzm] = Math.max(0, Math.min((int) (d3 + (d5 * 1.772d)), 255)) | (iZzm5 << 24) | iMax | (Math.max(0, Math.min((int) ((d3 - (0.34414d * d5)) - (d4 * 0.71414d)), 255)) << 8);
            i6++;
            i4 = 0;
        }
        zzakvVar.zzc = true;
    }

    @Nullable
    public final zzct zza() {
        int i3;
        if (this.zzd == 0 || this.zze == 0 || this.zzh == 0 || this.zzi == 0) {
            return null;
        }
        zzed zzedVar = this.zza;
        if (zzedVar.zze() == 0 || zzedVar.zzd() != zzedVar.zze() || !this.zzc) {
            return null;
        }
        zzedVar.zzL(0);
        int i4 = this.zzh * this.zzi;
        int[] iArr = new int[i4];
        int i5 = 0;
        while (i5 < i4) {
            int iZzm = this.zza.zzm();
            if (iZzm != 0) {
                i3 = i5 + 1;
                iArr[i5] = this.zzb[iZzm];
            } else {
                int iZzm2 = this.zza.zzm();
                if (iZzm2 != 0) {
                    int iZzm3 = iZzm2 & 63;
                    if ((iZzm2 & 64) != 0) {
                        iZzm3 = (iZzm3 << 8) | this.zza.zzm();
                    }
                    i3 = iZzm3 + i5;
                    Arrays.fill(iArr, i5, i3, (iZzm2 & 128) == 0 ? this.zzb[0] : this.zzb[this.zza.zzm()]);
                }
            }
            i5 = i3;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, this.zzh, this.zzi, Bitmap.Config.ARGB_8888);
        zzcr zzcrVar = new zzcr();
        zzcrVar.zzc(bitmapCreateBitmap);
        zzcrVar.zzh(this.zzf / this.zzd);
        zzcrVar.zzi(0);
        zzcrVar.zze(this.zzg / this.zze, 0);
        zzcrVar.zzf(0);
        zzcrVar.zzk(this.zzh / this.zzd);
        zzcrVar.zzd(this.zzi / this.zze);
        return zzcrVar.zzp();
    }

    public final void zze() {
        this.zzd = 0;
        this.zze = 0;
        this.zzf = 0;
        this.zzg = 0;
        this.zzh = 0;
        this.zzi = 0;
        this.zza.zzI(0);
        this.zzc = false;
    }
}
