package com.google.firebase.installations.time;

/* JADX INFO: loaded from: classes.dex */
public class SystemClock implements Clock {

    /* JADX INFO: renamed from: a */
    private static SystemClock f91104a;

    private SystemClock() {
    }

    /* JADX INFO: renamed from: a */
    public static SystemClock m85219a() {
        if (f91104a == null) {
            f91104a = new SystemClock();
        }
        return f91104a;
    }

    @Override // com.google.firebase.installations.time.Clock
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}
