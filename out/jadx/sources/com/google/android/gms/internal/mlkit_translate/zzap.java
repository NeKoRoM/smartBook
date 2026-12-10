package com.google.android.gms.internal.mlkit_translate;

import com.json.C13832nb;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes14.dex */
class zzap extends zzaq {
    final zzam zza;

    @CheckForNull
    final Character zzb;

    zzap(zzam zzamVar, @CheckForNull Character ch) {
        this.zza = zzamVar;
        if (ch != null && zzamVar.zzd(C13832nb.f102278T)) {
            throw new IllegalArgumentException(zzi.zza("Padding character %s was already in alphabet", ch));
        }
        this.zzb = ch;
    }

    zzap(String str, String str2, @CheckForNull Character ch) {
        this(new zzam(str, str2.toCharArray()), ch);
    }

    public final boolean equals(@CheckForNull Object obj) {
        if (obj instanceof zzap) {
            zzap zzapVar = (zzap) obj;
            if (this.zza.equals(zzapVar.zza) && Objects.equals(this.zzb, zzapVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Character ch = this.zzb;
        return Objects.hashCode(ch) ^ this.zza.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        sb.append(this.zza);
        if (8 % this.zza.zza != 0) {
            if (this.zzb == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(this.zzb);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzaq
    int zza(byte[] bArr, CharSequence charSequence) throws zzao {
        zzam zzamVar;
        CharSequence charSequenceZzc = zzc(charSequence);
        if (!this.zza.zzc(charSequenceZzc.length())) {
            throw new zzao("Invalid input length " + charSequenceZzc.length());
        }
        int i3 = 0;
        int i4 = 0;
        while (i3 < charSequenceZzc.length()) {
            long jZzb = 0;
            int i5 = 0;
            int i6 = 0;
            while (true) {
                zzamVar = this.zza;
                if (i5 >= zzamVar.zzb) {
                    break;
                }
                jZzb <<= zzamVar.zza;
                if (i3 + i5 < charSequenceZzc.length()) {
                    jZzb |= (long) this.zza.zzb(charSequenceZzc.charAt(i6 + i3));
                    i6++;
                }
                i5++;
            }
            int i7 = zzamVar.zzc;
            int i8 = i6 * zzamVar.zza;
            int i9 = (i7 - 1) * 8;
            while (i9 >= (i7 * 8) - i8) {
                bArr[i4] = (byte) ((jZzb >>> i9) & 255);
                i9 -= 8;
                i4++;
            }
            i3 += this.zza.zzb;
        }
        return i4;
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzaq
    final int zzb(int i3) {
        return (int) (((((long) this.zza.zza) * ((long) i3)) + 7) / 8);
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzaq
    final CharSequence zzc(CharSequence charSequence) {
        charSequence.getClass();
        if (this.zzb == null) {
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
}
