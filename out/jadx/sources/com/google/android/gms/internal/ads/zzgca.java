package com.google.android.gms.internal.ads;

import com.json.C13832nb;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes7.dex */
class zzgca extends zzgcb {

    @CheckForNull
    private volatile zzgcb zza;
    final zzgbw zzb;

    @CheckForNull
    final Character zzc;

    zzgca(zzgbw zzgbwVar, @CheckForNull Character ch) {
        this.zzb = zzgbwVar;
        if (ch != null && zzgbwVar.zze(C13832nb.f102278T)) {
            throw new IllegalArgumentException(zzfxf.zzb("Padding character %s was already in alphabet", ch));
        }
        this.zzc = ch;
    }

    zzgca(String str, String str2, @CheckForNull Character ch) {
        this(new zzgbw(str, str2.toCharArray()), ch);
    }

    public final boolean equals(@CheckForNull Object obj) {
        if (obj instanceof zzgca) {
            zzgca zzgcaVar = (zzgca) obj;
            if (this.zzb.equals(zzgcaVar.zzb) && Objects.equals(this.zzc, zzgcaVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Character ch = this.zzc;
        return Objects.hashCode(ch) ^ this.zzb.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        sb.append(this.zzb);
        if (8 % this.zzb.zzb != 0) {
            if (this.zzc == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(this.zzc);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzgcb
    int zza(byte[] bArr, CharSequence charSequence) throws zzgbz {
        zzgbw zzgbwVar;
        CharSequence charSequenceZzg = zzg(charSequence);
        if (!this.zzb.zzd(charSequenceZzg.length())) {
            throw new zzgbz("Invalid input length " + charSequenceZzg.length());
        }
        int i3 = 0;
        int i4 = 0;
        while (i3 < charSequenceZzg.length()) {
            long jZzb = 0;
            int i5 = 0;
            int i6 = 0;
            while (true) {
                zzgbwVar = this.zzb;
                if (i5 >= zzgbwVar.zzc) {
                    break;
                }
                jZzb <<= zzgbwVar.zzb;
                if (i3 + i5 < charSequenceZzg.length()) {
                    jZzb |= (long) this.zzb.zzb(charSequenceZzg.charAt(i6 + i3));
                    i6++;
                }
                i5++;
            }
            int i7 = zzgbwVar.zzd;
            int i8 = i6 * zzgbwVar.zzb;
            int i9 = (i7 - 1) * 8;
            while (i9 >= (i7 * 8) - i8) {
                bArr[i4] = (byte) ((jZzb >>> i9) & 255);
                i9 -= 8;
                i4++;
            }
            i3 += this.zzb.zzc;
        }
        return i4;
    }

    zzgcb zzb(zzgbw zzgbwVar, @CheckForNull Character ch) {
        return new zzgca(zzgbwVar, ch);
    }

    @Override // com.google.android.gms.internal.ads.zzgcb
    void zzc(Appendable appendable, byte[] bArr, int i3, int i4) throws IOException {
        int i5 = 0;
        zzfwq.zzj(0, i4, bArr.length);
        while (i5 < i4) {
            zzh(appendable, bArr, i5, Math.min(this.zzb.zzd, i4 - i5));
            i5 += this.zzb.zzd;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgcb
    final int zzd(int i3) {
        return (int) (((((long) this.zzb.zzb) * ((long) i3)) + 7) / 8);
    }

    @Override // com.google.android.gms.internal.ads.zzgcb
    final int zze(int i3) {
        zzgbw zzgbwVar = this.zzb;
        return zzgbwVar.zzc * zzgck.zzb(i3, zzgbwVar.zzd, RoundingMode.CEILING);
    }

    @Override // com.google.android.gms.internal.ads.zzgcb
    public final zzgcb zzf() {
        zzgcb zzgcbVarZzb = this.zza;
        if (zzgcbVarZzb == null) {
            zzgbw zzgbwVar = this.zzb;
            zzgbw zzgbwVarZzc = zzgbwVar.zzc();
            zzgcbVarZzb = zzgbwVarZzc == zzgbwVar ? this : zzb(zzgbwVarZzc, this.zzc);
            this.zza = zzgcbVarZzb;
        }
        return zzgcbVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgcb
    final CharSequence zzg(CharSequence charSequence) {
        charSequence.getClass();
        if (this.zzc == null) {
            return charSequence;
        }
        int length = charSequence.length();
        do {
            length--;
            if (length < 0) {
                break;
            }
        } while (charSequence.charAt(length) == '=');
        return charSequence.subSequence(0, length + 1);
    }

    final void zzh(Appendable appendable, byte[] bArr, int i3, int i4) throws IOException {
        zzfwq.zzj(i3, i3 + i4, bArr.length);
        int i5 = 0;
        zzfwq.zze(i4 <= this.zzb.zzd);
        long j3 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            j3 = (j3 | ((long) (bArr[i3 + i6] & 255))) << 8;
        }
        int i7 = (i4 + 1) * 8;
        zzgbw zzgbwVar = this.zzb;
        while (i5 < i4 * 8) {
            long j4 = j3 >>> ((i7 - zzgbwVar.zzb) - i5);
            zzgbw zzgbwVar2 = this.zzb;
            appendable.append(zzgbwVar2.zza(zzgbwVar2.zza & ((int) j4)));
            i5 += this.zzb.zzb;
        }
        if (this.zzc != null) {
            while (i5 < this.zzb.zzd * 8) {
                this.zzc.charValue();
                appendable.append(C13832nb.f102278T);
                i5 += this.zzb.zzb;
            }
        }
    }
}
