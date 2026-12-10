package com.pgl.ssdk;

/* JADX INFO: renamed from: com.pgl.ssdk.H */
/* JADX INFO: loaded from: classes12.dex */
public class C18297H implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: c */
    private static volatile C18297H f130453c;

    /* JADX INFO: renamed from: b */
    private volatile boolean f130455b = false;

    /* JADX INFO: renamed from: a */
    private final Thread.UncaughtExceptionHandler f130454a = Thread.getDefaultUncaughtExceptionHandler();

    private C18297H() {
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    /* JADX INFO: renamed from: b */
    public static C18297H m119218b() {
        if (f130453c == null) {
            synchronized (C18297H.class) {
                try {
                    if (f130453c == null) {
                        f130453c = new C18297H();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f130453c;
    }

    /* JADX INFO: renamed from: a */
    public boolean m119219a() {
        return this.f130455b;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        this.f130455b = true;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f130454a;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }
}
