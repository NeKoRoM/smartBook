package com.json;

/* JADX INFO: renamed from: com.ironsource.g9 */
/* JADX INFO: loaded from: classes2.dex */
public class C13508g9 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    private Thread.UncaughtExceptionHandler f100309a;

    C13508g9(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f100309a = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        CrashReportWrapper crashReportWrapper = new CrashReportWrapper(th);
        if (crashReportWrapper.getIsIronsourceCrash()) {
            new C14210wb(crashReportWrapper.getStackTrace(), "" + System.currentTimeMillis(), "Crash").m98761a();
        }
        this.f100309a.uncaughtException(thread, th);
    }
}
