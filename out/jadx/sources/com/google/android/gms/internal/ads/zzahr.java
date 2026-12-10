package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class zzahr {
    private final zzed zza = new zzed(8);
    private int zzb;

    private final long zzb(zzacs zzacsVar) throws IOException {
        int i3;
        zzacg zzacgVar = (zzacg) zzacsVar;
        int i4 = 0;
        zzacgVar.zzm(this.zza.zzN(), 0, 1, false);
        int i5 = this.zza.zzN()[0] & 255;
        if (i5 == 0) {
            return Long.MIN_VALUE;
        }
        int i6 = 128;
        int i7 = 0;
        while (true) {
            i3 = i7 + 1;
            if ((i5 & i6) != 0) {
                break;
            }
            i6 >>= 1;
            i7 = i3;
        }
        int i8 = i5 & (~i6);
        zzacgVar.zzm(this.zza.zzN(), 1, i7, false);
        while (i4 < i7) {
            i4++;
            i8 = (this.zza.zzN()[i4] & 255) + (i8 << 8);
        }
        this.zzb += i3;
        return i8;
    }

    public final boolean zza(zzacs zzacsVar) throws IOException {
        long jZzd = zzacsVar.zzd();
        long j3 = 1024;
        if (jZzd != -1 && jZzd <= 1024) {
            j3 = jZzd;
        }
        zzacg zzacgVar = (zzacg) zzacsVar;
        zzacgVar.zzm(this.zza.zzN(), 0, 4, false);
        long jZzu = this.zza.zzu();
        this.zzb = 4;
        while (jZzu != 440786851) {
            int i3 = (int) j3;
            int i4 = this.zzb + 1;
            this.zzb = i4;
            if (i4 == i3) {
                return false;
            }
            zzacgVar.zzm(this.zza.zzN(), 0, 1, false);
            jZzu = ((jZzu << 8) & (-256)) | ((long) (this.zza.zzN()[0] & 255));
        }
        long jZzb = zzb(zzacsVar);
        long j4 = this.zzb;
        if (jZzb != Long.MIN_VALUE) {
            long j5 = j4 + jZzb;
            if (jZzd == -1 || j5 < jZzd) {
                while (true) {
                    long j6 = this.zzb;
                    if (j6 < j5) {
                        if (zzb(zzacsVar) == Long.MIN_VALUE) {
                            return false;
                        }
                        long jZzb2 = zzb(zzacsVar);
                        if (jZzb2 < 0) {
                            return false;
                        }
                        if (jZzb2 != 0) {
                            int i5 = (int) jZzb2;
                            zzacgVar.zzl(i5, false);
                            this.zzb += i5;
                        }
                    } else if (j6 == j5) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
