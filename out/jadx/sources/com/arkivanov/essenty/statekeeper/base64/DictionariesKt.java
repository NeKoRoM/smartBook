package com.arkivanov.essenty.statekeeper.base64;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0010\u0019\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0004\"\u001a\u0010\u0005\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\t\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\u0001\u0010\b¨\u0006\n"}, m150671d2 = {"", "a", "[C", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()[C", "dictionary", "", "[I", "()[I", "backDictionary", "state-keeper_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class DictionariesKt {

    /* JADX INFO: renamed from: a */
    private static final char[] f61841a;

    /* JADX INFO: renamed from: b */
    private static final int[] f61842b;

    static {
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        Intrinsics.m151743i(charArray, "toCharArray(...)");
        f61841a = charArray;
        int[] iArr = new int[128];
        for (int i3 = 0; i3 < 128; i3++) {
            iArr[i3] = ArraysKt.m150922A0(f61841a, (char) i3);
        }
        f61842b = iArr;
    }

    /* JADX INFO: renamed from: a */
    public static final int[] m55199a() {
        return f61842b;
    }

    /* JADX INFO: renamed from: b */
    public static final char[] m55200b() {
        return f61841a;
    }
}
