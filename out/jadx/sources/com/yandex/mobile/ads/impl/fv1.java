package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes8.dex */
final class fv1 {

    /* JADX INFO: renamed from: a */
    public final int f152547a;

    /* JADX INFO: renamed from: b */
    public final int f152548b;

    /* JADX INFO: renamed from: c */
    public final int f152549c;

    /* JADX INFO: renamed from: d */
    public final int f152550d;

    /* JADX INFO: renamed from: e */
    public final int f152551e;

    private fv1(int i3, int i4, int i5, int i6, int i7) {
        this.f152547a = i3;
        this.f152548b = i4;
        this.f152549c = i5;
        this.f152550d = i6;
        this.f152551e = i7;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0032  */
    @Nullable
    /* JADX INFO: renamed from: a */
    public static fv1 m136468a(String str) {
        if (!str.startsWith("Format:")) {
            throw new IllegalArgumentException();
        }
        String[] strArrSplit = TextUtils.split(str.substring(7), StringUtils.COMMA);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        for (int i7 = 0; i7 < strArrSplit.length; i7++) {
            String strM137755b = C21863je.m137755b(strArrSplit[i7].trim());
            strM137755b.getClass();
            switch (strM137755b) {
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
        return new fv1(i3, i4, i5, i6, strArrSplit.length);
    }
}
