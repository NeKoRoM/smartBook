package com.arkivanov.essenty.statekeeper.base64;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, m150671d2 = {"", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([B)Ljava/lang/String;", "array", "a", "state-keeper_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class EncoderKt {
    /* JADX INFO: renamed from: a */
    public static final String m55201a(byte[] array) {
        int i3;
        Intrinsics.m151744j(array, "array");
        StringBuilder sb = new StringBuilder(((array.length / 3) * 4) + 1);
        int i4 = 0;
        int i5 = 0;
        while (i5 < array.length && (i3 = i5 + 3) <= array.length) {
            int i6 = (array[i5 + 2] & 255) | ((array[i5] & 255) << 16) | ((array[i5 + 1] & 255) << 8);
            sb.append(DictionariesKt.m55200b()[i6 >> 18]);
            sb.append(DictionariesKt.m55200b()[(i6 >> 12) & 63]);
            sb.append(DictionariesKt.m55200b()[(i6 >> 6) & 63]);
            sb.append(DictionariesKt.m55200b()[i6 & 63]);
            i5 = i3;
        }
        if (i5 < array.length) {
            while (i5 < array.length) {
                i4 = (i4 << 8) | (array[i5] & 255);
                i5++;
            }
            int i7 = 3 - (i5 % 3);
            int i8 = i4 << (i7 * 8);
            sb.append(DictionariesKt.m55200b()[i8 >> 18]);
            sb.append(DictionariesKt.m55200b()[(i8 >> 12) & 63]);
            char c3 = DictionariesKt.m55200b()[(i8 >> 6) & 63];
            char c4 = DictionariesKt.m55200b()[i8 & 63];
            if (i7 == 0) {
                sb.append(c3);
                sb.append(c4);
            } else if (i7 == 1) {
                sb.append(c3);
                sb.append(C13832nb.f102278T);
            } else if (i7 == 2) {
                sb.append("==");
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: b */
    public static final String m55202b(byte[] bArr) {
        Intrinsics.m151744j(bArr, "<this>");
        return m55201a(bArr);
    }
}
