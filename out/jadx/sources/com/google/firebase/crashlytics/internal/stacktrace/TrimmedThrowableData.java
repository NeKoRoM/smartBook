package com.google.firebase.crashlytics.internal.stacktrace;

import java.util.Stack;

/* JADX INFO: loaded from: classes5.dex */
public class TrimmedThrowableData {

    /* JADX INFO: renamed from: a */
    public final String f89922a;

    /* JADX INFO: renamed from: b */
    public final String f89923b;

    /* JADX INFO: renamed from: c */
    public final StackTraceElement[] f89924c;

    /* JADX INFO: renamed from: d */
    public final TrimmedThrowableData f89925d;

    private TrimmedThrowableData(String str, String str2, StackTraceElement[] stackTraceElementArr, TrimmedThrowableData trimmedThrowableData) {
        this.f89922a = str;
        this.f89923b = str2;
        this.f89924c = stackTraceElementArr;
        this.f89925d = trimmedThrowableData;
    }

    /* JADX INFO: renamed from: a */
    public static TrimmedThrowableData m83670a(Throwable th, StackTraceTrimmingStrategy stackTraceTrimmingStrategy) {
        Stack stack = new Stack();
        while (th != null) {
            stack.push(th);
            th = th.getCause();
        }
        TrimmedThrowableData trimmedThrowableData = null;
        while (!stack.isEmpty()) {
            Throwable th2 = (Throwable) stack.pop();
            trimmedThrowableData = new TrimmedThrowableData(th2.getLocalizedMessage(), th2.getClass().getName(), stackTraceTrimmingStrategy.mo83667a(th2.getStackTrace()), trimmedThrowableData);
        }
        return trimmedThrowableData;
    }
}
