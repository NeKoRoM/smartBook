package com.facebook.ads.redexgen.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dg */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC9459dg implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C9458df A01;
    public final /* synthetic */ Exception A02;

    public RunnableC9459dg(C9458df c9458df, int i3, Exception exc) {
        this.A01 = c9458df;
        this.A00 = i3;
        this.A02 = exc;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            try {
                if (this.A01.A01) {
                    this.A01.A04(this.A01.A05.AAy());
                    this.A01.A04.postDelayed(this.A01.A0A, this.A00);
                }
            } catch (Exception e3) {
                StackTraceElement[] innerTrace = e3.getStackTrace();
                StackTraceElement[] result = this.A02.getStackTrace();
                StackTraceElement[] callerTrace = (StackTraceElement[]) Arrays.copyOf(innerTrace, innerTrace.length + result.length);
                System.arraycopy(result, 0, callerTrace, innerTrace.length, result.length);
                e3.setStackTrace(callerTrace);
                throw e3;
            }
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
