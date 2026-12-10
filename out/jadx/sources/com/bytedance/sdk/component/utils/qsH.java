package com.bytedance.sdk.component.utils;

import com.applovin.exoplayer2.common.base.Ascii;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public class qsH {
    private static final byte[] AlY;
    private static final int DSW;

    /* JADX INFO: renamed from: Sg */
    private static final byte[] f64638Sg;
    private static final byte[] YFl;

    /* JADX INFO: renamed from: tN */
    private static final byte[] f64639tN;

    /* JADX INFO: renamed from: vc */
    private static final byte[] f64640vc;

    /* JADX INFO: renamed from: wN */
    private static final byte[] f64641wN;

    static {
        byte[] bArr = {-1, -40, -1};
        YFl = bArr;
        byte[] bArr2 = {-119, 80, 78, 71, Ascii.f52480CR, 10, Ascii.SUB, 10};
        f64638Sg = bArr2;
        byte[] bArr3 = {0, 0, 1, 0};
        f64639tN = bArr3;
        byte[] bArrYFl = YFl("BM");
        AlY = bArrYFl;
        f64641wN = YFl("GIF87a");
        f64640vc = YFl("GIF89a");
        DSW = ((Integer) Collections.max(Arrays.asList(Integer.valueOf(bArr.length), Integer.valueOf(bArr2.length), Integer.valueOf(bArr3.length), Integer.valueOf(bArrYFl.length), 6))).intValue();
    }

    private static boolean AlY(byte[] bArr) {
        return (bArr.length >= 6 && YFl(bArr, f64641wN)) || YFl(bArr, f64640vc);
    }

    /* JADX INFO: renamed from: Sg */
    private static boolean m57509Sg(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = YFl;
        return length >= bArr2.length && YFl(bArr, bArr2);
    }

    public static int YFl() {
        return DSW;
    }

    public static final String YFl(byte[] bArr) {
        if (m57509Sg(bArr)) {
            return "jpeg";
        }
        if (m57510tN(bArr)) {
            return "png";
        }
        if (AlY(bArr)) {
            return "gif";
        }
        if (m57512wN(bArr)) {
            return "bmp";
        }
        return m57511vc(bArr) ? "ico" : "other";
    }

    private static boolean YFl(byte[] bArr, byte[] bArr2) {
        return YFl(bArr, bArr2, 0);
    }

    private static boolean YFl(byte[] bArr, byte[] bArr2, int i3) {
        if (bArr2.length + i3 > bArr.length) {
            return false;
        }
        for (int i4 = 0; i4 < bArr2.length; i4++) {
            if (bArr[i3 + i4] != bArr2[i4]) {
                return false;
            }
        }
        return true;
    }

    private static byte[] YFl(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException e3) {
            throw new RuntimeException("ASCII not found!", e3);
        }
    }

    /* JADX INFO: renamed from: tN */
    private static boolean m57510tN(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = f64638Sg;
        return length >= bArr2.length && YFl(bArr, bArr2);
    }

    /* JADX INFO: renamed from: vc */
    private static boolean m57511vc(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = f64639tN;
        return length >= bArr2.length && YFl(bArr, bArr2);
    }

    /* JADX INFO: renamed from: wN */
    private static boolean m57512wN(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = AlY;
        return length >= bArr2.length && YFl(bArr, bArr2);
    }
}
