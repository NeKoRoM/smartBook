package com.google.android.gms.internal.ads;

import java.io.IOException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes9.dex */
final class zzgbx extends zzgca {
    final char[] zza;

    private zzgbx(zzgbw zzgbwVar) {
        super(zzgbwVar, null);
        this.zza = new char[512];
        zzfwq.zze(zzgbwVar.zzf.length == 16);
        for (int i3 = 0; i3 < 256; i3++) {
            this.zza[i3] = zzgbwVar.zza(i3 >>> 4);
            this.zza[i3 | 256] = zzgbwVar.zza(i3 & 15);
        }
    }

    zzgbx(String str, String str2) {
        this(new zzgbw("base16()", "0123456789ABCDEF".toCharArray()));
    }

    @Override // com.google.android.gms.internal.ads.zzgca, com.google.android.gms.internal.ads.zzgcb
    final int zza(byte[] bArr, CharSequence charSequence) throws zzgbz {
        if (charSequence.length() % 2 == 1) {
            throw new zzgbz("Invalid input length " + charSequence.length());
        }
        int i3 = 0;
        int i4 = 0;
        while (i3 < charSequence.length()) {
            bArr[i4] = (byte) ((this.zzb.zzb(charSequence.charAt(i3)) << 4) | this.zzb.zzb(charSequence.charAt(i3 + 1)));
            i3 += 2;
            i4++;
        }
        return i4;
    }

    @Override // com.google.android.gms.internal.ads.zzgca
    final zzgcb zzb(zzgbw zzgbwVar, @CheckForNull Character ch) {
        return new zzgbx(zzgbwVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgca, com.google.android.gms.internal.ads.zzgcb
    final void zzc(Appendable appendable, byte[] bArr, int i3, int i4) throws IOException {
        zzfwq.zzj(0, i4, bArr.length);
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = bArr[i5] & 255;
            appendable.append(this.zza[i6]);
            appendable.append(this.zza[i6 | 256]);
        }
    }
}
