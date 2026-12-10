package com.dynatrace.android.agent.crash;

import com.dynatrace.android.agent.util.Utility;
import com.json.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: loaded from: classes9.dex */
public class JavaStacktraceProcessor implements StacktraceProcessor {

    /* JADX INFO: renamed from: a */
    private final Throwable f68736a;

    /* JADX INFO: renamed from: b */
    private final int f68737b;

    /* JADX INFO: renamed from: c */
    private final int f68738c;

    /* JADX INFO: renamed from: d */
    private final int f68739d;

    /* JADX INFO: renamed from: e */
    private final int f68740e;

    public JavaStacktraceProcessor(Throwable th, int i3) {
        this(th, i3, 128000, 1000, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);
    }

    JavaStacktraceProcessor(Throwable th, int i3, int i4, int i5, int i6) {
        this.f68736a = th;
        this.f68737b = i3;
        this.f68738c = i4;
        this.f68739d = i5;
        this.f68740e = i6;
    }

    /* JADX INFO: renamed from: b */
    private String m61302b() {
        StringBuilder sb = new StringBuilder();
        int length = 0;
        int length2 = 0;
        int i3 = 0;
        for (Throwable cause = this.f68736a; cause != null && length < this.f68737b && length2 <= this.f68738c; cause = cause.getCause()) {
            if (length > 0) {
                sb.append("\nCaused by: ");
                length2 += 12;
            }
            String strM61303c = m61303c(cause.toString(), i3, length > 0);
            String[] strArrSplit = strM61303c.split("\n");
            if (strArrSplit.length > this.f68737b - length) {
                int i4 = 0;
                while (length < this.f68737b) {
                    if (i4 > 0) {
                        sb.append("\n");
                    }
                    sb.append(strArrSplit[i4]);
                    length2 = sb.length();
                    length++;
                    i4++;
                }
                break;
            }
            sb.append(strM61303c);
            length2 = sb.length();
            length += strArrSplit.length;
            int length3 = sb.length();
            StackTraceElement[] stackTrace = cause.getStackTrace();
            if (stackTrace != null) {
                int iMin = Math.min(stackTrace.length, this.f68737b - length);
                int i5 = 0;
                while (true) {
                    int i6 = length3;
                    i3 = length2;
                    length2 = i6;
                    if (i5 >= iMin || length2 >= this.f68738c) {
                        break;
                    }
                    sb.append("\n");
                    sb.append("\tat ");
                    sb.append(stackTrace[i5]);
                    length3 = sb.length();
                    length++;
                    i5++;
                }
            } else {
                i3 = length2;
                length2 = length3;
            }
        }
        return length2 > this.f68738c ? sb.substring(0, i3).trim() : sb.toString().trim();
    }

    /* JADX INFO: renamed from: c */
    private String m61303c(String str, int i3, boolean z2) {
        if (str == null) {
            return "";
        }
        int iMin = Math.min(Math.max(0, (this.f68738c - i3) - (z2 ? 12 : 0)), this.f68739d);
        return str.length() > iMin ? str.substring(0, iMin) : str;
    }

    @Override // com.dynatrace.android.agent.crash.StacktraceProcessor
    /* JADX INFO: renamed from: a */
    public StacktraceData mo61304a() {
        return new StacktraceData(Utility.m61506o(this.f68736a.getClass().getName(), this.f68740e), Utility.m61506o(this.f68736a.toString(), this.f68739d), m61302b(), PlatformType.JAVA);
    }
}
