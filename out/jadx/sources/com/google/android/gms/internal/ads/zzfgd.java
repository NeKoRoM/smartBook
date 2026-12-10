package com.google.android.gms.internal.ads;

import android.util.Base64;
import androidx.annotation.VisibleForTesting;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class zzfgd {
    @VisibleForTesting
    public zzfgd() {
        try {
            zzggr.zza();
        } catch (GeneralSecurityException e3) {
            com.google.android.gms.ads.internal.util.zze.zza("Failed to Configure Aead. ".concat(e3.toString()));
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e3, "CryptoUtils.registerAead");
        }
    }

    public static final String zza() {
        byte[] byteArray;
        try {
            zzggf zzggfVarZzb = zzggf.zzb(zzgfz.zza(zzgnv.zzb().zza("AES128_GCM")));
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                zzgfp.zzb(zzggfVarZzb, zzgfo.zzb(byteArrayOutputStream));
                byteArray = byteArrayOutputStream.toByteArray();
            } catch (IOException unused) {
                throw new GeneralSecurityException("Serialize keyset failed");
            }
        } catch (GeneralSecurityException e3) {
            com.google.android.gms.ads.internal.util.zze.zza("Failed to generate key".concat(e3.toString()));
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e3, "CryptoUtils.generateKey");
            byteArray = new byte[0];
        }
        return Base64.encodeToString(byteArray, 11);
    }

    @Nullable
    public static final String zzb(byte[] bArr, byte[] bArr2, String str, zzdsh zzdshVar) {
        zzggf zzggfVarZzc = zzc(str);
        if (zzggfVarZzc != null) {
            try {
                byte[] bArrZza = ((zzgfm) zzggfVarZzc.zzd(zzgpa.zzd(), zzgfm.class)).zza(bArr, bArr2);
                zzdshVar.zzb().put("ds", "1");
                return new String(bArrZza, C16907C.UTF8_NAME);
            } catch (UnsupportedEncodingException | UnsupportedOperationException | GeneralSecurityException e3) {
                com.google.android.gms.ads.internal.util.zze.zza("Failed to decrypt ".concat(e3.toString()));
                com.google.android.gms.ads.internal.zzv.zzp().zzw(e3, "CryptoUtils.decrypt");
                zzdshVar.zzb().put("dsf", e3.toString());
            }
        }
        return null;
    }

    @Nullable
    private static final zzggf zzc(String str) {
        try {
            try {
                return zzgfp.zza(zzgfn.zzb(Base64.decode(str, 11)));
            } catch (IOException unused) {
                throw new GeneralSecurityException("Parse keyset failed");
            }
        } catch (GeneralSecurityException e3) {
            com.google.android.gms.ads.internal.util.zze.zza("Failed to get keysethandle".concat(e3.toString()));
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e3, "CryptoUtils.getHandle");
            return null;
        }
    }
}
