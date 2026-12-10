package io.appmetrica.analytics.impl;

import java.util.ArrayList;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Dm */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC23427Dm {
    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    /* JADX INFO: renamed from: a */
    public static C23402Cm m144084a(Throwable th, int i3, int i4) {
        StackTraceElement[] stackTrace;
        C23402Cm c23402CmM144084a;
        ArrayList arrayList;
        String name = th.getClass().getName();
        String message = th.getMessage();
        try {
            stackTrace = th.getStackTrace();
        } catch (Throwable unused) {
            stackTrace = new StackTraceElement[0];
        }
        ArrayList arrayList2 = new ArrayList(stackTrace.length);
        for (StackTraceElement stackTraceElement : stackTrace) {
            arrayList2.add(new C23450Ek(stackTraceElement));
        }
        Throwable cause = th.getCause();
        if (cause == null) {
            c23402CmM144084a = null;
        } else {
            if (i4 >= i3) {
                cause = null;
            }
            if (cause != null) {
                c23402CmM144084a = m144084a(cause, 30, i4 + 1);
            } else {
                c23402CmM144084a = null;
            }
        }
        if (i4 < i3) {
            Throwable[] suppressed = th.getSuppressed();
            arrayList = new ArrayList(suppressed.length);
            for (Throwable th2 : suppressed) {
                arrayList.add(m144084a(th2, 1, i4));
            }
        } else {
            arrayList = null;
        }
        return new C23402Cm(name, message, arrayList2, c23402CmM144084a, arrayList);
    }
}
