package io.appmetrica.analytics.logger.common.impl;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: io.appmetrica.analytics.logger.common.impl.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C24673e {

    /* JADX INFO: renamed from: a */
    public final Pattern f166171a = Pattern.compile("[\\p{Space},;]");

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r3 == (-1)) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:?, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        if (r3 == (-1)) goto L8;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m146042a(Matcher matcher, int i3, int i4) {
        int iStart;
        int iM146042a;
        if (i4 < i3) {
            return -1;
        }
        int i5 = ((i4 - i3) / 2) + i3;
        matcher.region(i5, i4);
        if (matcher.find()) {
            iStart = matcher.start();
            iM146042a = m146042a(matcher, iStart + 1, i4);
        } else {
            matcher.region(i3, i5);
            if (!matcher.find()) {
                return -1;
            }
            iStart = matcher.start();
            iM146042a = m146042a(matcher, iStart + 1, i5);
        }
    }
}
