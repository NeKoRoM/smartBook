package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
final class zzamp {
    private static final byte[] zzd = {0, 0, 1};
    public int zza;
    public int zzb;
    public byte[] zzc = new byte[128];
    private boolean zze;
    private int zzf;

    public zzamp(int i3) {
    }

    public final void zza(byte[] bArr, int i3, int i4) {
        if (this.zze) {
            int i5 = i4 - i3;
            byte[] bArr2 = this.zzc;
            int length = bArr2.length;
            int i6 = this.zza + i5;
            if (length < i6) {
                this.zzc = Arrays.copyOf(bArr2, i6 + i6);
            }
            System.arraycopy(bArr, i3, this.zzc, this.zza, i5);
            this.zza += i5;
        }
    }

    public final void zzb() {
        this.zze = false;
        this.zza = 0;
        this.zzf = 0;
    }

    public final boolean zzc(int i3, int i4) {
        int i5 = this.zzf;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i3 == 179 || i3 == 181) {
                            this.zza -= i4;
                            this.zze = false;
                            return true;
                        }
                    } else if ((i3 & PsExtractor.VIDEO_STREAM_MASK) != 32) {
                        zzdt.zzf("H263Reader", "Unexpected start code value");
                        zzb();
                    } else {
                        this.zzb = this.zza;
                        this.zzf = 4;
                    }
                } else if (i3 > 31) {
                    zzdt.zzf("H263Reader", "Unexpected start code value");
                    zzb();
                } else {
                    this.zzf = 3;
                }
            } else if (i3 != 181) {
                zzdt.zzf("H263Reader", "Unexpected start code value");
                zzb();
            } else {
                this.zzf = 2;
            }
        } else if (i3 == 176) {
            this.zzf = 1;
            this.zze = true;
        }
        zza(zzd, 0, 3);
        return false;
    }
}
