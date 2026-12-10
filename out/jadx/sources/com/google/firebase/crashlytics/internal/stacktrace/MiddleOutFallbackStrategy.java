package com.google.firebase.crashlytics.internal.stacktrace;

/* JADX INFO: loaded from: classes14.dex */
public class MiddleOutFallbackStrategy implements StackTraceTrimmingStrategy {

    /* JADX INFO: renamed from: a */
    private final int f89917a;

    /* JADX INFO: renamed from: b */
    private final StackTraceTrimmingStrategy[] f89918b;

    /* JADX INFO: renamed from: c */
    private final MiddleOutStrategy f89919c;

    public MiddleOutFallbackStrategy(int i3, StackTraceTrimmingStrategy... stackTraceTrimmingStrategyArr) {
        this.f89917a = i3;
        this.f89918b = stackTraceTrimmingStrategyArr;
        this.f89919c = new MiddleOutStrategy(i3);
    }

    @Override // com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy
    /* JADX INFO: renamed from: a */
    public StackTraceElement[] mo83667a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= this.f89917a) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArrMo83667a = stackTraceElementArr;
        for (StackTraceTrimmingStrategy stackTraceTrimmingStrategy : this.f89918b) {
            if (stackTraceElementArrMo83667a.length <= this.f89917a) {
                break;
            }
            stackTraceElementArrMo83667a = stackTraceTrimmingStrategy.mo83667a(stackTraceElementArr);
        }
        return stackTraceElementArrMo83667a.length > this.f89917a ? this.f89919c.mo83667a(stackTraceElementArrMo83667a) : stackTraceElementArrMo83667a;
    }
}
