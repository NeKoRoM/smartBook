package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes8.dex */
public final class zzajf {
    public final boolean zza;

    @Nullable
    public final String zzb;
    public final zzadw zzc;
    public final int zzd;

    @Nullable
    public final byte[] zze;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public zzajf(boolean z2, @Nullable String str, int i3, byte[] bArr, int i4, int i5, @Nullable byte[] bArr2) {
        byte b3 = 0;
        int i6 = 1;
        zzdb.zzd((i3 == 0) ^ (bArr2 == null));
        this.zza = z2;
        this.zzb = str;
        this.zzd = i3;
        this.zze = bArr2;
        if (str != null) {
            switch (str.hashCode()) {
                case 3046605:
                    if (!str.equals(C16907C.CENC_TYPE_cbc1)) {
                        b3 = -1;
                    } else {
                        b3 = 2;
                    }
                    break;
                case 3046671:
                    if (!str.equals(C16907C.CENC_TYPE_cbcs)) {
                        b3 = -1;
                    } else {
                        b3 = 3;
                    }
                    break;
                case 3049879:
                    if (!str.equals(C16907C.CENC_TYPE_cenc)) {
                        b3 = -1;
                    }
                    break;
                case 3049895:
                    if (!str.equals(C16907C.CENC_TYPE_cens)) {
                        b3 = -1;
                    } else {
                        b3 = 1;
                    }
                    break;
                default:
                    b3 = -1;
                    break;
            }
            if (b3 != 0 && b3 != 1) {
                if (b3 == 2 || b3 == 3) {
                    i6 = 2;
                } else {
                    zzdt.zzf("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
                }
            }
        }
        this.zzc = new zzadw(i6, bArr, i4, i5);
    }
}
