package com.json.mediationsdk.logger;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.logger.d */
/* JADX INFO: loaded from: classes10.dex */
public class C13779d implements Thread.UncaughtExceptionHandler {
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "Thread name =" + thread.getName(), th);
    }
}
