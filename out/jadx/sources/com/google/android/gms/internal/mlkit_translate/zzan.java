package com.google.android.gms.internal.mlkit_translate;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes10.dex */
final class zzan extends zzap {
    zzan(String str, String str2, @CheckForNull Character ch) {
        zzam zzamVar = new zzam(str, str2.toCharArray());
        super(zzamVar, ch);
        zzf.zzc(zzamVar.zze.length == 64);
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzap, com.google.android.gms.internal.mlkit_translate.zzaq
    final int zza(byte[] bArr, CharSequence charSequence) throws zzao {
        CharSequence charSequenceZzc = zzc(charSequence);
        if (!this.zza.zzc(charSequenceZzc.length())) {
            throw new zzao("Invalid input length " + charSequenceZzc.length());
        }
        int i3 = 0;
        int i4 = 0;
        while (i3 < charSequenceZzc.length()) {
            int i5 = i4 + 1;
            int iZzb = (this.zza.zzb(charSequenceZzc.charAt(i3)) << 18) | (this.zza.zzb(charSequenceZzc.charAt(i3 + 1)) << 12);
            bArr[i4] = (byte) (iZzb >>> 16);
            int i6 = i3 + 2;
            if (i6 < charSequenceZzc.length()) {
                int i7 = i3 + 3;
                int iZzb2 = iZzb | (this.zza.zzb(charSequenceZzc.charAt(i6)) << 6);
                int i8 = i4 + 2;
                bArr[i5] = (byte) ((iZzb2 >>> 8) & 255);
                if (i7 < charSequenceZzc.length()) {
                    i3 += 4;
                    i4 += 3;
                    bArr[i8] = (byte) ((iZzb2 | this.zza.zzb(charSequenceZzc.charAt(i7))) & 255);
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
}
