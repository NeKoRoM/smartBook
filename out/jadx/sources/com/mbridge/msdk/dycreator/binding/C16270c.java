package com.mbridge.msdk.dycreator.binding;

/* JADX INFO: renamed from: com.mbridge.msdk.dycreator.binding.c */
/* JADX INFO: loaded from: classes11.dex */
public final class C16270c {

    /* JADX INFO: renamed from: a */
    private static volatile C16270c f122515a;

    private C16270c() {
    }

    /* JADX INFO: renamed from: a */
    public static C16270c m111804a() {
        if (f122515a == null) {
            synchronized (C16270c.class) {
                try {
                    if (f122515a == null) {
                        f122515a = new C16270c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f122515a;
    }
}
