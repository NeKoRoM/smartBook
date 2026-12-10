package com.google.android.gms.internal.ads;

import android.text.Layout;

/* JADX INFO: loaded from: classes.dex */
final class zzalw {
    public CharSequence zzc;
    public long zza = 0;
    public long zzb = 0;
    public int zzd = 2;
    public float zze = -3.4028235E38f;
    public int zzf = 1;
    public int zzg = 0;
    public float zzh = -3.4028235E38f;
    public int zzi = Integer.MIN_VALUE;
    public float zzj = 1.0f;
    public int zzk = Integer.MIN_VALUE;

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    /* JADX WARN: Code duplicated, block: B:21:0x0036  */
    /* JADX WARN: Code duplicated, block: B:29:0x0060  */
    /* JADX WARN: Code duplicated, block: B:31:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x007d  */
    public final zzcr zza() {
        Layout.Alignment alignment;
        float f3 = this.zzh;
        float f4 = -3.4028235E38f;
        if (f3 == -3.4028235E38f) {
            int i3 = this.zzd;
            if (i3 != 4) {
                f3 = i3 != 5 ? 0.5f : 1.0f;
            } else {
                f3 = 0.0f;
            }
        }
        int i4 = this.zzi;
        if (i4 == Integer.MIN_VALUE) {
            int i5 = this.zzd;
            if (i5 == 1) {
                i4 = 0;
            } else if (i5 == 3) {
                i4 = 2;
            } else if (i5 == 4) {
                i4 = 0;
            } else if (i5 != 5) {
                i4 = 1;
            } else {
                i4 = 2;
            }
        }
        zzcr zzcrVar = new zzcr();
        int i6 = this.zzd;
        if (i6 == 1) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i6 == 2) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else if (i6 == 3) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (i6 == 4) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i6 != 5) {
            zzdt.zzf("WebvttCueParser", "Unknown textAlignment: " + i6);
            alignment = null;
        } else {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        }
        zzcrVar.zzm(alignment);
        float f5 = this.zze;
        int i7 = this.zzf;
        if (f5 != -3.4028235E38f && i7 == 0 && (f5 < 0.0f || f5 > 1.0f)) {
            f4 = 1.0f;
        } else if (f5 != -3.4028235E38f) {
            f4 = f5;
        } else if (i7 == 0) {
            f4 = 1.0f;
        }
        zzcrVar.zze(f4, i7);
        zzcrVar.zzf(this.zzg);
        zzcrVar.zzh(f3);
        zzcrVar.zzi(i4);
        float f6 = this.zzj;
        if (i4 == 0) {
            f3 = 1.0f - f3;
        } else if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException(String.valueOf(i4));
            }
        } else if (f3 <= 0.5f) {
            f3 += f3;
        } else {
            float f7 = 1.0f - f3;
            f3 = f7 + f7;
        }
        zzcrVar.zzk(Math.min(f6, f3));
        zzcrVar.zzo(this.zzk);
        CharSequence charSequence = this.zzc;
        if (charSequence != null) {
            zzcrVar.zzl(charSequence);
        }
        return zzcrVar;
    }
}
