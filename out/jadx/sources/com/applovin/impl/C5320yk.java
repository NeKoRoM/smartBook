package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: renamed from: com.applovin.impl.yk */
/* JADX INFO: loaded from: classes4.dex */
final class C5320yk {

    /* JADX INFO: renamed from: a */
    public final int f60691a;

    /* JADX INFO: renamed from: b */
    public final int f60692b;

    /* JADX INFO: renamed from: c */
    public final int f60693c;

    /* JADX INFO: renamed from: d */
    public final int f60694d;

    /* JADX INFO: renamed from: e */
    public final int f60695e;

    private C5320yk(int i3, int i4, int i5, int i6, int i7) {
        this.f60691a = i3;
        this.f60692b = i4;
        this.f60693c = i5;
        this.f60694d = i6;
        this.f60695e = i7;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0033  */
    /* JADX INFO: renamed from: a */
    public static C5320yk m54180a(String str) {
        AbstractC4198b1.m46366a(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), StringUtils.COMMA);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        for (int i7 = 0; i7 < strArrSplit.length; i7++) {
            String lowerCase = Ascii.toLowerCase(strArrSplit[i7].trim());
            lowerCase.hashCode();
            switch (lowerCase) {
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
        return new C5320yk(i3, i4, i5, i6, strArrSplit.length);
    }
}
