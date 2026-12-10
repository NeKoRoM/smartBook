package com.google.android.gms.internal.ads;

import java.io.IOException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes8.dex */
final class zzgby extends zzgca {
    private zzgby(zzgbw zzgbwVar, @CheckForNull Character ch) {
        super(zzgbwVar, ch);
        zzfwq.zze(zzgbwVar.zzf.length == 64);
    }

    zzgby(String str, String str2, @CheckForNull Character ch) {
        this(new zzgbw(str, str2.toCharArray()), ch);
    }

    @Override // com.google.android.gms.internal.ads.zzgca, com.google.android.gms.internal.ads.zzgcb
    final int zza(byte[] bArr, CharSequence charSequence) throws zzgbz {
        CharSequence charSequenceZzg = zzg(charSequence);
        if (!this.zzb.zzd(charSequenceZzg.length())) {
            throw new zzgbz("Invalid input length " + charSequenceZzg.length());
        }
        int i3 = 0;
        int i4 = 0;
        while (i3 < charSequenceZzg.length()) {
            int i5 = i4 + 1;
            int iZzb = (this.zzb.zzb(charSequenceZzg.charAt(i3)) << 18) | (this.zzb.zzb(charSequenceZzg.charAt(i3 + 1)) << 12);
            bArr[i4] = (byte) (iZzb >>> 16);
            int i6 = i3 + 2;
            if (i6 < charSequenceZzg.length()) {
                int i7 = i3 + 3;
                int iZzb2 = iZzb | (this.zzb.zzb(charSequenceZzg.charAt(i6)) << 6);
                int i8 = i4 + 2;
                bArr[i5] = (byte) ((iZzb2 >>> 8) & 255);
                if (i7 < charSequenceZzg.length()) {
                    i3 += 4;
                    i4 += 3;
                    bArr[i8] = (byte) ((iZzb2 | this.zzb.zzb(charSequenceZzg.charAt(i7))) & 255);
                } else {
                    i4 = i8;
                    i3 = i7;
                }
            } else {
                i3 = i6;
                i4 = i5;
            }
        }
        return i4;
    }

    @Override // com.google.android.gms.internal.ads.zzgca
    final zzgcb zzb(zzgbw zzgbwVar, @CheckForNull Character ch) {
        return new zzgby(zzgbwVar, ch);
    }

    @Override // com.google.android.gms.internal.ads.zzgca, com.google.android.gms.internal.ads.zzgcb
    final void zzc(Appendable appendable, byte[] bArr, int i3, int i4) throws IOException {
        int i5 = 0;
        zzfwq.zzj(0, i4, bArr.length);
        for (int i6 = i4; i6 >= 3; i6 -= 3) {
            int i7 = bArr[i5] & 255;
            int i8 = ((bArr[i5 + 1] & 255) << 8) | (i7 << 16) | (bArr[i5 + 2] & 255);
            appendable.append(this.zzb.zza(i8 >>> 18));
            appendable.append(this.zzb.zza((i8 >>> 12) & 63));
            appendable.append(this.zzb.zza((i8 >>> 6) & 63));
            appendable.append(this.zzb.zza(i8 & 63));
            i5 += 3;
        }
        if (i5 < i4) {
            zzh(appendable, bArr, i5, i4 - i5);
        }
    }
}
