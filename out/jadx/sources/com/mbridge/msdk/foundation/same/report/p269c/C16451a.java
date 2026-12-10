package com.mbridge.msdk.foundation.same.report.p269c;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.c.a */
/* JADX INFO: loaded from: classes13.dex */
public class C16451a {

    /* JADX INFO: renamed from: a */
    public static final String f123344a = "a";

    /* JADX INFO: renamed from: b */
    private static C16451a f123345b;

    private C16451a() {
    }

    /* JADX INFO: renamed from: a */
    public static C16451a m112676a() {
        if (f123345b == null) {
            synchronized (C16451a.class) {
                try {
                    if (f123345b == null) {
                        f123345b = new C16451a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f123345b;
    }
}
