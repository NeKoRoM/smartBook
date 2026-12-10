package com.google.android.exoplayer2.text.ssa;

import android.text.TextUtils;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.base.Ascii;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
final class SsaDialogueFormat {

    /* JADX INFO: renamed from: a */
    public final int f79030a;

    /* JADX INFO: renamed from: b */
    public final int f79031b;

    /* JADX INFO: renamed from: c */
    public final int f79032c;

    /* JADX INFO: renamed from: d */
    public final int f79033d;

    /* JADX INFO: renamed from: e */
    public final int f79034e;

    private SsaDialogueFormat(int i3, int i4, int i5, int i6, int i7) {
        this.f79030a = i3;
        this.f79031b = i4;
        this.f79032c = i5;
        this.f79033d = i6;
        this.f79034e = i7;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0033  */
    /* JADX INFO: renamed from: a */
    public static SsaDialogueFormat m72401a(String str) {
        Assertions.m73582a(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), StringUtils.COMMA);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        for (int i7 = 0; i7 < strArrSplit.length; i7++) {
            String strM79169e = Ascii.m79169e(strArrSplit[i7].trim());
            strM79169e.hashCode();
            switch (strM79169e) {
                case "end":
                    i4 = i7;
                    break;
                case "text":
                    i6 = i7;
                    break;
                case "start":
                    i3 = i7;
                    break;
                case "style":
                    i5 = i7;
                    break;
            }
        }
        if (i3 == -1 || i4 == -1 || i6 == -1) {
            return null;
        }
        return new SsaDialogueFormat(i3, i4, i5, i6, strArrSplit.length);
    }
}
