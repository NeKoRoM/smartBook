package com.google.android.gms.internal.mlkit_translate;

import com.json.C13832nb;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzaq {
    private static final zzaq zza;

    static {
        Character chValueOf = Character.valueOf(C13832nb.f102278T);
        zza = new zzan("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", chValueOf);
        new zzan("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", chValueOf);
        new zzap("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", chValueOf);
        new zzap("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", chValueOf);
        zzam zzamVar = new zzam("base16()", "0123456789ABCDEF".toCharArray());
        new zzap(zzamVar, null);
        char[] cArr = new char[512];
        zzf.zzc(zzamVar.zze.length == 16);
        for (int i3 = 0; i3 < 256; i3++) {
            cArr[i3] = zzamVar.zza(i3 >>> 4);
            cArr[i3 | 256] = zzamVar.zza(i3 & 15);
        }
    }

    zzaq() {
    }

    public static zzaq zzd() {
        return zza;
    }

    abstract int zza(byte[] bArr, CharSequence charSequence) throws zzao;

    abstract int zzb(int i3);

    CharSequence zzc(CharSequence charSequence) {
        throw null;
    }

    public final byte[] zze(CharSequence charSequence) {
        try {
            CharSequence charSequenceZzc = zzc(charSequence);
            int iZzb = zzb(charSequenceZzc.length());
            byte[] bArr = new byte[iZzb];
            int iZza = zza(bArr, charSequenceZzc);
            if (iZza == iZzb) {
                return bArr;
            }
            byte[] bArr2 = new byte[iZza];
            System.arraycopy(bArr, 0, bArr2, 0, iZza);
            return bArr2;
        } catch (zzao e3) {
            throw new IllegalArgumentException(e3);
        }
    }
}
