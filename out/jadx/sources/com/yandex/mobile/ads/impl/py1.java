package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes6.dex */
public final class py1 {

    /* JADX INFO: renamed from: a */
    public final boolean f157014a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final String f157015b;

    /* JADX INFO: renamed from: c */
    public final ty1.C22530a f157016c;

    /* JADX INFO: renamed from: d */
    public final int f157017d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public final byte[] f157018e;

    public py1(boolean z2, @Nullable String str, int i3, byte[] bArr, int i4, int i5, @Nullable byte[] bArr2) {
        C21988le.m138531a((bArr2 == null) ^ (i3 == 0));
        this.f157014a = z2;
        this.f157015b = str;
        this.f157017d = i3;
        this.f157018e = bArr2;
        this.f157016c = new ty1.C22530a(m139919a(str), i4, i5, bArr);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    private static int m139919a(@Nullable String str) {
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
                oo0.m139506d("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
            case 2:
            case 3:
                return 1;
        }
    }
}
