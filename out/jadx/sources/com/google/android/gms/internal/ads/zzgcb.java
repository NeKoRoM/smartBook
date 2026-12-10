package com.google.android.gms.internal.ads;

import com.json.C13832nb;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzgcb {
    private static final zzgcb zza;

    static {
        Character chValueOf = Character.valueOf(C13832nb.f102278T);
        new zzgby("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", chValueOf);
        new zzgby("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", chValueOf);
        new zzgca("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", chValueOf);
        new zzgca("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", chValueOf);
        zza = new zzgbx("base16()", "0123456789ABCDEF");
    }

    zzgcb() {
    }

    public static zzgcb zzi() {
        return zza;
    }

    abstract int zza(byte[] bArr, CharSequence charSequence) throws zzgbz;

    abstract void zzc(Appendable appendable, byte[] bArr, int i3, int i4) throws IOException;

    abstract int zzd(int i3);

    abstract int zze(int i3);

    public abstract zzgcb zzf();

    CharSequence zzg(CharSequence charSequence) {
        throw null;
    }

    public final String zzj(byte[] bArr, int i3, int i4) {
        zzfwq.zzj(0, i4, bArr.length);
        StringBuilder sb = new StringBuilder(zze(i4));
        try {
            zzc(sb, bArr, 0, i4);
            return sb.toString();
        } catch (IOException e3) {
            throw new AssertionError(e3);
        }
    }

    public final byte[] zzk(CharSequence charSequence) {
        try {
            CharSequence charSequenceZzg = zzg(charSequence);
            int iZzd = zzd(charSequenceZzg.length());
            byte[] bArr = new byte[iZzd];
            int iZza = zza(bArr, charSequenceZzg);
            if (iZza == iZzd) {
                return bArr;
            }
            byte[] bArr2 = new byte[iZza];
            System.arraycopy(bArr, 0, bArr2, 0, iZza);
            return bArr2;
        } catch (zzgbz e3) {
            throw new IllegalArgumentException(e3);
        }
    }
}
