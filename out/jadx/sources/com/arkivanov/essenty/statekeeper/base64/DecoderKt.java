package com.arkivanov.essenty.statekeeper.base64;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, m150671d2 = {"", "", "a", "(Ljava/lang/String;)[B", "encoded", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "state-keeper_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DecoderKt {
    /* JADX INFO: renamed from: a */
    public static final byte[] m55197a(String str) {
        Intrinsics.m151744j(str, "<this>");
        return m55198b(str);
    }

    /* JADX INFO: renamed from: b */
    public static final byte[] m55198b(String encoded) {
        Intrinsics.m151744j(encoded, "encoded");
        int i3 = 0;
        if (StringsKt.m158041n0(encoded)) {
            return new byte[0];
        }
        int length = encoded.length();
        byte[] bArr = new byte[length];
        int[] iArrM55199a = DictionariesKt.m55199a();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i4 < encoded.length()) {
            i4++;
            char cCharAt = encoded.charAt(i4);
            if (Intrinsics.m151746l(cCharAt, 32) > 0) {
                if (cCharAt == '=') {
                    break;
                }
                int i8 = (cCharAt < 0 || cCharAt > ArraysKt.m151004u0(iArrM55199a)) ? -1 : iArrM55199a[cCharAt];
                if (i8 == -1) {
                    throw new IllegalStateException(("Unexpected character " + cCharAt + " (" + ((int) cCharAt) + ")) in " + encoded).toString());
                }
                i5 = (i5 << 6) | i8;
                i6++;
                if (i6 == 4) {
                    bArr[i7] = (byte) (i5 >> 16);
                    bArr[i7 + 1] = (byte) ((i5 >> 8) & 255);
                    bArr[i7 + 2] = (byte) (i5 & 255);
                    i7 += 3;
                    i5 = 0;
                    i6 = 0;
                }
            }
        }
        int i9 = 0;
        while (i4 < encoded.length()) {
            int i10 = i4 + 1;
            char cCharAt2 = encoded.charAt(i4);
            if (Intrinsics.m151746l(cCharAt2, 32) > 0) {
                if (cCharAt2 != '=') {
                    throw new IllegalStateException("Check failed.");
                }
                i9++;
                i5 <<= 6;
                i6++;
            }
            i4 = i10;
        }
        if (i6 == 4) {
            bArr[i7] = (byte) (i5 >> 16);
            bArr[i7 + 1] = (byte) ((i5 >> 8) & 255);
            bArr[i7 + 2] = (byte) (i5 & 255);
            i7 = (i7 + 3) - i9;
        } else {
            i3 = i6;
        }
        if (i3 != 0) {
            throw new IllegalStateException(("buffered: " + i3).toString());
        }
        if (i7 >= length) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i7);
        Intrinsics.m151743i(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }
}
