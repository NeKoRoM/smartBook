package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes11.dex */
public final class zzgvw implements zzgfm {
    private final zzgwm zza;
    private final zzggi zzb;
    private final int zzc;
    private final byte[] zzd;

    private zzgvw(zzgwm zzgwmVar, zzggi zzggiVar, int i3, byte[] bArr) {
        this.zza = zzgwmVar;
        this.zzb = zzggiVar;
        this.zzc = i3;
        this.zzd = bArr;
    }

    public static zzgfm zzb(zzgha zzghaVar) throws GeneralSecurityException {
        zzgvp zzgvpVar = new zzgvp(zzghaVar.zzd().zzd(zzgfv.zza()), zzghaVar.zzb().zzd());
        String strValueOf = String.valueOf(zzghaVar.zzb().zzg());
        return new zzgvw(zzgvpVar, new zzgwr(new zzgwq("HMAC".concat(strValueOf), new SecretKeySpec(zzghaVar.zze().zzd(zzgfv.zza()), "HMAC")), zzghaVar.zzb().zze()), zzghaVar.zzb().zze(), zzghaVar.zzc().zzc());
    }

    @Override // com.google.android.gms.internal.ads.zzgfm
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzd;
        int i3 = this.zzc;
        int length = bArr3.length;
        int length2 = bArr.length;
        if (length2 < i3 + length) {
            throw new GeneralSecurityException("Decryption failed (ciphertext too short).");
        }
        if (!zzgpj.zzc(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, this.zzd.length, length2 - this.zzc);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, length2 - this.zzc, length2);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        if (MessageDigest.isEqual(((zzgwr) this.zzb).zzc(zzgvu.zzb(bArr2, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8))), bArrCopyOfRange2)) {
            return this.zza.zza(bArrCopyOfRange);
        }
        throw new GeneralSecurityException("invalid MAC");
    }
}
