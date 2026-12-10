package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public final class TrackEncryptionBox {

    /* JADX INFO: renamed from: a */
    public final boolean f75817a;

    /* JADX INFO: renamed from: b */
    public final String f75818b;

    /* JADX INFO: renamed from: c */
    public final TrackOutput.CryptoData f75819c;

    /* JADX INFO: renamed from: d */
    public final int f75820d;

    /* JADX INFO: renamed from: e */
    public final byte[] f75821e;

    public TrackEncryptionBox(boolean z2, String str, int i3, byte[] bArr, int i4, int i5, byte[] bArr2) {
        Assertions.m73582a((bArr2 == null) ^ (i3 == 0));
        this.f75817a = z2;
        this.f75818b = str;
        this.f75820d = i3;
        this.f75821e = bArr2;
        this.f75819c = new TrackOutput.CryptoData(m69766a(str), bArr, i4, i5);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    private static int m69766a(String str) {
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
                Log.m73742i("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
            case 2:
            case 3:
                return 1;
        }
    }
}
