package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.mo */
/* JADX INFO: loaded from: classes11.dex */
public final class C4729mo {

    /* JADX INFO: renamed from: a */
    public final boolean f56805a;

    /* JADX INFO: renamed from: b */
    public final String f56806b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4883qo.a f56807c;

    /* JADX INFO: renamed from: d */
    public final int f56808d;

    /* JADX INFO: renamed from: e */
    public final byte[] f56809e;

    public C4729mo(boolean z2, String str, int i3, byte[] bArr, int i4, int i5, byte[] bArr2) {
        AbstractC4198b1.m46366a((bArr2 == null) ^ (i3 == 0));
        this.f56805a = z2;
        this.f56806b = str;
        this.f56808d = i3;
        this.f56809e = bArr2;
        this.f56807c = new InterfaceC4883qo.a(m50163a(str), bArr, i4, i5);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    private static int m50163a(String str) {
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
                AbstractC4791oc.m50452d("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
            case 2:
            case 3:
                return 1;
        }
    }
}
