package com.apm.insight.p034l;

/* JADX INFO: renamed from: com.apm.insight.l.w */
/* JADX INFO: loaded from: classes.dex */
public final class C3988w {
    /* JADX INFO: renamed from: a */
    public static Thread m45108a(Runnable runnable, String str) {
        if (runnable == null) {
            return null;
        }
        Thread thread = str == null ? new Thread(runnable) : new Thread(runnable, str);
        thread.start();
        return thread;
    }
}
