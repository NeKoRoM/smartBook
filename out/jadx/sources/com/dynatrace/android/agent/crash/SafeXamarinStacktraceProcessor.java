package com.dynatrace.android.agent.crash;

import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;

/* JADX INFO: loaded from: classes7.dex */
class SafeXamarinStacktraceProcessor implements StacktraceProcessor {

    /* JADX INFO: renamed from: d */
    private static final String f68748d = Global.f68522a + "SafeXamarinCrashProcessor";

    /* JADX INFO: renamed from: a */
    private final Throwable f68749a;

    /* JADX INFO: renamed from: b */
    private final String f68750b;

    /* JADX INFO: renamed from: c */
    private final int f68751c;

    public SafeXamarinStacktraceProcessor(Throwable th, String str, int i3) {
        this.f68749a = th;
        this.f68750b = str;
        this.f68751c = i3;
    }

    @Override // com.dynatrace.android.agent.crash.StacktraceProcessor
    /* JADX INFO: renamed from: a */
    public StacktraceData mo61304a() {
        try {
            return new XamarinStacktraceProcessor(this.f68750b, this.f68751c).mo61304a();
        } catch (Exception e3) {
            if (Global.f68523b) {
                Utility.m61510s(f68748d, "invalid Xamarin crash", e3);
            }
            return new JavaStacktraceProcessor(this.f68749a, this.f68751c).mo61304a();
        }
    }
}
