package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class cd0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final cd0 f150935a = new cd0();

    /* JADX INFO: renamed from: b */
    @JvmField
    @NotNull
    public static final ByteString f150936b = ByteString.INSTANCE.encodeUtf8("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final String[] f150937c = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* JADX INFO: renamed from: d */
    @NotNull
    private static final String[] f150938d = new String[64];

    /* JADX INFO: renamed from: e */
    @NotNull
    private static final String[] f150939e;

    static {
        String[] strArr = new String[256];
        for (int i3 = 0; i3 < 256; i3++) {
            String binaryString = Integer.toBinaryString(i3);
            Intrinsics.m151743i(binaryString, "toBinaryString(...)");
            strArr[i3] = StringsKt.m157962I(v12.m141839a("%8s", binaryString), ' ', '0', false, 4, null);
        }
        f150939e = strArr;
        String[] strArr2 = f150938d;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i4 = iArr[0];
        strArr2[i4 | 8] = strArr2[i4] + "|PADDED";
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i5 = 0; i5 < 3; i5++) {
            int i6 = iArr2[i5];
            int i7 = iArr[0];
            String[] strArr3 = f150938d;
            int i8 = i7 | i6;
            strArr3[i8] = strArr3[i7] + "|" + strArr3[i6];
            strArr3[i8 | 8] = strArr3[i7] + "|" + strArr3[i6] + "|PADDED";
        }
        int length = f150938d.length;
        for (int i9 = 0; i9 < length; i9++) {
            String[] strArr4 = f150938d;
            if (strArr4[i9] == null) {
                strArr4[i9] = f150939e[i9];
            }
        }
    }

    private cd0() {
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static String m134874a(int i3) {
        String[] strArr = f150937c;
        return i3 < strArr.length ? strArr[i3] : v12.m141839a("0x%02x", Integer.valueOf(i3));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0063  */
    @NotNull
    /* JADX INFO: renamed from: a */
    public static String m134875a(boolean z2, int i3, int i4, int i5, int i6) {
        String strJ;
        String str;
        String strM134874a = m134874a(i5);
        if (i6 == 0) {
            strJ = "";
        } else if (i5 == 2 || i5 == 3) {
            strJ = f150939e[i6];
        } else if (i5 == 4 || i5 == 6) {
            strJ = i6 == 1 ? "ACK" : f150939e[i6];
        } else if (i5 == 7 || i5 == 8) {
            strJ = f150939e[i6];
        } else {
            String[] strArr = f150938d;
            if (i6 < strArr.length) {
                str = strArr[i6];
                Intrinsics.m151741g(str);
            } else {
                str = f150939e[i6];
            }
            String str2 = str;
            if (i5 != 5 || (i6 & 4) == 0) {
                strJ = (i5 != 0 || (i6 & 32) == 0) ? str2 : StringsKt.m157963J(str2, "PRIORITY", "COMPRESSED", false, 4, null);
            } else {
                strJ = StringsKt.m157963J(str2, "HEADERS", "PUSH_PROMISE", false, 4, null);
            }
        }
        return v12.m141839a("%s 0x%08x %5d %-13s %s", z2 ? "<<" : ">>", Integer.valueOf(i3), Integer.valueOf(i4), strM134874a, strJ);
    }
}
