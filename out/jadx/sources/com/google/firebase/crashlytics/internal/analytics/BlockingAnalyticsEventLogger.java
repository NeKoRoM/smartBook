package com.google.firebase.crashlytics.internal.analytics;

import android.os.Bundle;
import com.google.firebase.crashlytics.internal.Logger;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes11.dex */
public class BlockingAnalyticsEventLogger implements AnalyticsEventReceiver, AnalyticsEventLogger {

    /* JADX INFO: renamed from: a */
    private final CrashlyticsOriginAnalyticsEventLogger f89121a;

    /* JADX INFO: renamed from: b */
    private final int f89122b;

    /* JADX INFO: renamed from: c */
    private final TimeUnit f89123c;

    /* JADX INFO: renamed from: e */
    private CountDownLatch f89125e;

    /* JADX INFO: renamed from: d */
    private final Object f89124d = new Object();

    /* JADX INFO: renamed from: f */
    private boolean f89126f = false;

    public BlockingAnalyticsEventLogger(CrashlyticsOriginAnalyticsEventLogger crashlyticsOriginAnalyticsEventLogger, int i3, TimeUnit timeUnit) {
        this.f89121a = crashlyticsOriginAnalyticsEventLogger;
        this.f89122b = i3;
        this.f89123c = timeUnit;
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger
    /* JADX INFO: renamed from: a */
    public void mo82675a(String str, Bundle bundle) {
        synchronized (this.f89124d) {
            try {
                Logger.m82701f().m82708i("Logging event " + str + " to Firebase Analytics with params " + bundle);
                this.f89125e = new CountDownLatch(1);
                this.f89126f = false;
                this.f89121a.mo82675a(str, bundle);
                Logger.m82701f().m82708i("Awaiting app exception callback from Analytics...");
                try {
                    if (this.f89125e.await(this.f89122b, this.f89123c)) {
                        this.f89126f = true;
                        Logger.m82701f().m82708i("App exception callback received from Analytics listener.");
                    } else {
                        Logger.m82701f().m82710k("Timeout exceeded while awaiting app exception callback from Analytics listener.");
                    }
                } catch (InterruptedException unused) {
                    Logger.m82701f().m82704d("Interrupted while awaiting app exception callback from Analytics listener.");
                }
                this.f89125e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventReceiver
    public void onEvent(String str, Bundle bundle) {
        CountDownLatch countDownLatch = this.f89125e;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }
}
