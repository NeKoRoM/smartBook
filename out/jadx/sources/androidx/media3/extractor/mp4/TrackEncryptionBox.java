package androidx.media3.extractor.mp4;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class TrackEncryptionBox {

    /* JADX INFO: renamed from: a */
    public final boolean f44725a;

    /* JADX INFO: renamed from: b */
    public final String f44726b;

    /* JADX INFO: renamed from: c */
    public final TrackOutput.CryptoData f44727c;

    /* JADX INFO: renamed from: d */
    public final int f44728d;

    /* JADX INFO: renamed from: e */
    public final byte[] f44729e;

    public TrackEncryptionBox(boolean z2, String str, int i3, byte[] bArr, int i4, int i5, byte[] bArr2) {
        Assertions.m32640a((bArr2 == null) ^ (i3 == 0));
        this.f44725a = z2;
        this.f44726b = str;
        this.f44728d = i3;
        this.f44729e = bArr2;
        this.f44727c = new TrackOutput.CryptoData(m37831a(str), bArr, i4, i5);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    private static int m37831a(String str) {
        if (str == null) {
            return 1;
        }
        byte b3 = -1;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals(C16907C.CENC_TYPE_cbc1)) {
                    b3 = 0;
                }
                break;
            case 3046671:
                if (str.equals(C16907C.CENC_TYPE_cbcs)) {
                    b3 = 1;
                }
                break;
            case 3049879:
                if (str.equals(C16907C.CENC_TYPE_cenc)) {
                    b3 = 2;
                }
                break;
            case 3049895:
                if (str.equals(C16907C.CENC_TYPE_cens)) {
                    b3 = 3;
                }
                break;
        }
        switch (b3) {
            case 0:
            case 1:
                return 2;
            default:
                Log.m32767i("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
            case 2:
            case 3:
                return 1;
        }
    }
}
