package com.json.adqualitysdk.sdk.p209i;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hr */
/* JADX INFO: loaded from: classes7.dex */
public final class C13203hr {

    /* JADX INFO: renamed from: ﻐ */
    private static C13203hr f98462;

    /* JADX INFO: renamed from: ﾇ */
    private final C13200ho f98463 = new C13200ho();

    /* JADX INFO: renamed from: ﾒ */
    private final C13209hx f98464 = new C13209hx();

    private C13203hr() {
    }

    /* JADX INFO: renamed from: ﻐ */
    public static synchronized C13203hr m92755() {
        try {
            if (f98462 == null) {
                f98462 = new C13203hr();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f98462;
    }

    /* JADX INFO: renamed from: ﾒ */
    public static synchronized void m92756() {
        f98462 = null;
    }

    /* JADX INFO: renamed from: ｋ */
    public final C13209hx m92757() {
        return this.f98464;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final C13200ho m92758() {
        return this.f98463;
    }
}
