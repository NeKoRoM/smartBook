package com.dynatrace.android.agent.crash;

import com.dynatrace.android.agent.util.Utility;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes9.dex */
public class XamarinStacktraceProcessor implements StacktraceProcessor {

    /* JADX INFO: renamed from: a */
    private final String f68756a;

    /* JADX INFO: renamed from: b */
    private final int f68757b;

    /* JADX INFO: renamed from: c */
    private final int f68758c;

    /* JADX INFO: renamed from: d */
    private final int f68759d;

    /* JADX INFO: renamed from: e */
    private final int f68760e;

    public XamarinStacktraceProcessor(String str, int i3) {
        this(str, i3, 128000, 1000, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);
    }

    XamarinStacktraceProcessor(String str, int i3, int i4, int i5, int i6) {
        this.f68756a = str;
        this.f68757b = i3;
        this.f68758c = i4;
        this.f68759d = i5;
        this.f68760e = i6;
    }

    /* JADX INFO: renamed from: b */
    public static String m61311b(Throwable th) {
        while (th != null) {
            String message = th.getMessage();
            if (message != null && m61314e(message)) {
                return message;
            }
            th = th.getCause();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private String m61312c(String[] strArr, int i3) {
        StringBuilder sb = new StringBuilder();
        int iIndexOf = strArr[0].indexOf(" ---> ");
        if (iIndexOf < 0) {
            sb.append(strArr[0]);
            for (int i4 = 1; i4 < strArr.length && !strArr[i4].startsWith("  at ") && sb.length() < i3; i4++) {
                sb.append("\n");
                int iIndexOf2 = strArr[i4].indexOf(" ---> ");
                if (iIndexOf2 >= 0) {
                    sb.append(strArr[i4].substring(0, iIndexOf2));
                    break;
                }
                sb.append(strArr[i4]);
            }
        } else {
            sb.append(strArr[0].substring(0, iIndexOf));
        }
        return sb.length() > i3 ? sb.substring(0, i3) : sb.toString();
    }

    /* JADX INFO: renamed from: d */
    private String m61313d(String[] strArr) {
        if (strArr.length <= this.f68757b && this.f68756a.length() <= this.f68758c) {
            return this.f68756a;
        }
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        int length = 0;
        while (i3 < Math.min(strArr.length, this.f68757b)) {
            int i4 = i3 == 0 ? 0 : 1;
            if (strArr[i3].length() + length + i4 > this.f68758c) {
                break;
            }
            if (i4 > 0) {
                sb.append("\n");
            }
            sb.append(strArr[i3]);
            length += strArr[i3].length() + i4;
            i3++;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: e */
    private static boolean m61314e(String str) {
        for (String str2 : str.split("\n")) {
            if (str2.startsWith("  at ")) {
                return true;
            }
        }
        return false;
    }

    @Override // com.dynatrace.android.agent.crash.StacktraceProcessor
    /* JADX INFO: renamed from: a */
    public StacktraceData mo61304a() {
        String[] strArrSplit = this.f68756a.split("\n");
        if (strArrSplit.length < 1) {
            throw new IllegalArgumentException("no lines");
        }
        if (strArrSplit[0].startsWith("  at ")) {
            throw new IllegalArgumentException("no reason message available");
        }
        int iIndexOf = strArrSplit[0].indexOf(StringUtils.PROCESS_POSTFIX_DELIMITER);
        if (iIndexOf >= 0) {
            return new StacktraceData(Utility.m61506o(strArrSplit[0].substring(0, iIndexOf), this.f68760e), m61312c(strArrSplit, this.f68759d), m61313d(strArrSplit), PlatformType.XAMARIN);
        }
        throw new IllegalArgumentException("no exception name available");
    }
}
