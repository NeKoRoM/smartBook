package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
final class zzaua {
    static boolean zza;
    public static final /* synthetic */ int zzc = 0;
    private static MessageDigest zzd;
    private static final Object zze = new Object();
    private static final Object zzf = new Object();
    static final CountDownLatch zzb = new CountDownLatch(1);

    static zzato zza(byte[] bArr, String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        Vector vectorZzc = zzc(bArr, 255);
        if (vectorZzc == null || vectorZzc.isEmpty()) {
            return null;
        }
        zzato zzatoVarZza = zzatp.zza();
        int size = vectorZzc.size();
        for (int i3 = 0; i3 < size; i3++) {
            zzatoVarZza.zza(zzgxp.zzv(zzh((byte[]) vectorZzc.get(i3), str, false), 0, 256));
        }
        byte[] bArrZzf = zzf(bArr);
        zzgxp zzgxpVar = zzgxp.zzb;
        zzatoVarZza.zzb(zzgxp.zzv(bArrZzf, 0, bArrZzf.length));
        return zzatoVarZza;
    }

    static String zzb(byte[] bArr, String str) throws GeneralSecurityException, UnsupportedEncodingException {
        zzato zzatoVarZza = zza(bArr, str);
        return zzatt.zza(zzatoVarZza == null ? zzh(zzg(4096).zzaV(), str, true) : ((zzatp) zzatoVarZza.zzbr()).zzaV(), true);
    }

    static Vector zzc(byte[] bArr, int i3) {
        int length = bArr.length;
        if (length <= 0) {
            return null;
        }
        int i4 = length + 254;
        Vector vector = new Vector();
        for (int i5 = 0; i5 < i4 / 255; i5++) {
            int i6 = i5 * 255;
            try {
                int length2 = bArr.length;
                if (length2 - i6 > 255) {
                    length2 = i6 + 255;
                }
                vector.add(Arrays.copyOfRange(bArr, i6, length2));
            } catch (IndexOutOfBoundsException unused) {
                return null;
            }
        }
        return vector;
    }

    static void zze() {
        synchronized (zzf) {
            try {
                if (!zza) {
                    zza = true;
                    new Thread(new zzaty(null)).start();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static byte[] zzf(byte[] bArr) throws NoSuchAlgorithmException {
        byte[] bArrDigest;
        MessageDigest messageDigest;
        synchronized (zze) {
            try {
                zze();
                MessageDigest messageDigest2 = null;
                try {
                    if (zzb.await(2L, TimeUnit.SECONDS) && (messageDigest = zzd) != null) {
                        messageDigest2 = messageDigest;
                    }
                } catch (InterruptedException unused) {
                }
                if (messageDigest2 == null) {
                    throw new NoSuchAlgorithmException("Cannot compute hash");
                }
                messageDigest2.reset();
                messageDigest2.update(bArr);
                bArrDigest = zzd.digest();
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrDigest;
    }

    static zzata zzg(int i3) {
        zzasf zzasfVarZza = zzata.zza();
        zzasfVarZza.zzD(PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM);
        return (zzata) zzasfVarZza.zzbr();
    }

    private static byte[] zzh(byte[] bArr, String str, boolean z2) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        byte[] bArrArray;
        int length = bArr.length;
        int i3 = true != z2 ? 255 : 239;
        if (length > i3) {
            bArr = zzg(4096).zzaV();
        }
        int i4 = i3 + 1;
        int length2 = bArr.length;
        byte b3 = (byte) length2;
        if (length2 < i3) {
            byte[] bArr2 = new byte[i3 - length2];
            new SecureRandom().nextBytes(bArr2);
            bArrArray = ByteBuffer.allocate(i4).put(b3).put(bArr).put(bArr2).array();
        } else {
            bArrArray = ByteBuffer.allocate(i4).put(b3).put(bArr).array();
        }
        if (z2) {
            bArrArray = ByteBuffer.allocate(256).put(zzf(bArrArray)).put(bArrArray).array();
        }
        byte[] bArr3 = new byte[256];
        zzaub[] zzaubVarArr = new zzaup().zzcG;
        int length3 = zzaubVarArr.length;
        for (int i5 = 0; i5 < 12; i5++) {
            zzaubVarArr[i5].zza(bArrArray, bArr3);
        }
        if (str != null && str.length() > 0) {
            if (str.length() > 32) {
                str = str.substring(0, 32);
            }
            new zzatr(str.getBytes(C16907C.UTF8_NAME)).zza(bArr3);
        }
        return bArr3;
    }
}
