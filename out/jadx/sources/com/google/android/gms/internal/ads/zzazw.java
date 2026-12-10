package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes4.dex */
@ParametersAreNonnullByDefault
public final class zzazw extends zzazn {
    private MessageDigest zzb;
    private final int zzc;
    private final int zzd;

    public zzazw(int i3) {
        int i4 = i3 >> 3;
        this.zzc = (i3 & 7) > 0 ? i4 + 1 : i4;
        this.zzd = i3;
    }

    @Override // com.google.android.gms.internal.ads.zzazn
    public final byte[] zzb(String str) {
        synchronized (this.zza) {
            try {
                MessageDigest messageDigestZza = zza();
                this.zzb = messageDigestZza;
                if (messageDigestZza == null) {
                    return new byte[0];
                }
                messageDigestZza.reset();
                this.zzb.update(str.getBytes(Charset.forName(C16907C.UTF8_NAME)));
                byte[] bArrDigest = this.zzb.digest();
                int length = bArrDigest.length;
                int i3 = this.zzc;
                if (length > i3) {
                    length = i3;
                }
                byte[] bArr = new byte[length];
                System.arraycopy(bArrDigest, 0, bArr, 0, length);
                if ((this.zzd & 7) > 0) {
                    long j3 = 0;
                    for (int i4 = 0; i4 < length; i4++) {
                        if (i4 > 0) {
                            j3 <<= 8;
                        }
                        j3 += (long) (bArr[i4] & 255);
                    }
                    long j4 = j3 >>> (8 - (this.zzd & 7));
                    int i5 = this.zzc;
                    while (true) {
                        i5--;
                        if (i5 < 0) {
                            break;
                        }
                        bArr[i5] = (byte) (255 & j4);
                        j4 >>>= 8;
                    }
                }
                return bArr;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
