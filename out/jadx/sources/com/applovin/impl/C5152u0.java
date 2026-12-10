package com.applovin.impl;

import android.os.Handler;
import android.os.HandlerThread;
import com.applovin.impl.sdk.C5018j;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.applovin.impl.u0 */
/* JADX INFO: loaded from: classes3.dex */
public class C5152u0 {

    /* JADX INFO: renamed from: l */
    private static final C5152u0 f59332l = new C5152u0();

    /* JADX INFO: renamed from: b */
    private Handler f59334b;

    /* JADX INFO: renamed from: d */
    private Handler f59336d;

    /* JADX INFO: renamed from: g */
    private C5018j f59339g;

    /* JADX INFO: renamed from: h */
    private Thread f59340h;

    /* JADX INFO: renamed from: i */
    private long f59341i;

    /* JADX INFO: renamed from: j */
    private long f59342j;

    /* JADX INFO: renamed from: k */
    private long f59343k;

    /* JADX INFO: renamed from: a */
    private final AtomicLong f59333a = new AtomicLong(0);

    /* JADX INFO: renamed from: c */
    private final HandlerThread f59335c = new HandlerThread("AppLovinSdk:anr_detector");

    /* JADX INFO: renamed from: e */
    private final AtomicBoolean f59337e = new AtomicBoolean();

    /* JADX INFO: renamed from: f */
    private final AtomicBoolean f59338f = new AtomicBoolean();

    /* JADX INFO: renamed from: com.applovin.impl.u0$b */
    /* JADX INFO: loaded from: classes9.dex */
    private class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            if (C5152u0.this.f59337e.get()) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - C5152u0.this.f59333a.get();
            if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > C5152u0.this.f59341i) {
                C5152u0.this.m52756a();
                if (C5152u0.this.f59340h == null || C5152u0.this.f59340h.getStackTrace().length <= 0) {
                    str = "None";
                } else {
                    StackTraceElement stackTraceElement = C5152u0.this.f59340h.getStackTrace()[0];
                    str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
                }
                long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - C5018j.m51982l());
                HashMap map = new HashMap(3);
                map.put("top_main_method", str);
                map.put("source", C5152u0.this.f59339g.m52082r0() ? "non_first_session" : "first_session");
                map.put("details", "seconds_since_app_launch=" + seconds);
                C5152u0.this.f59339g.m51997D().m49512a(C4540ka.f55745M, (Map) map);
            }
            C5152u0.this.f59336d.postDelayed(this, C5152u0.this.f59343k);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.u0$c */
    /* JADX INFO: loaded from: classes10.dex */
    private class c implements Runnable {
        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C5152u0.this.f59337e.get()) {
                return;
            }
            C5152u0.this.f59333a.set(System.currentTimeMillis());
            C5152u0.this.f59334b.postDelayed(this, C5152u0.this.f59342j);
        }
    }

    private C5152u0() {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f59341i = timeUnit.toMillis(4L);
        this.f59342j = timeUnit.toMillis(3L);
        this.f59343k = timeUnit.toMillis(3L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m52756a() {
        if (this.f59338f.get()) {
            this.f59337e.set(true);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m52757a(C5018j c5018j) {
        if (this.f59338f.compareAndSet(false, true)) {
            this.f59339g = c5018j;
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.t60
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59181b.m52759b();
                }
            });
            this.f59341i = ((Long) c5018j.m52027a(C5097sj.f58820N5)).longValue();
            this.f59342j = ((Long) c5018j.m52027a(C5097sj.f58827O5)).longValue();
            this.f59343k = ((Long) c5018j.m52027a(C5097sj.f58834P5)).longValue();
            this.f59334b = new Handler(C5018j.m51984m().getMainLooper());
            this.f59335c.start();
            this.f59334b.post(new c());
            Handler handler = new Handler(this.f59335c.getLooper());
            this.f59336d = handler;
            handler.postDelayed(new b(), this.f59343k / 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m52759b() {
        this.f59340h = Thread.currentThread();
    }

    /* JADX INFO: renamed from: b */
    public static void m52760b(C5018j c5018j) {
        if (c5018j != null) {
            if (!((Boolean) c5018j.m52027a(C5097sj.f58813M5)).booleanValue() || AbstractC5325yp.m54263c(c5018j)) {
                f59332l.m52756a();
            } else {
                f59332l.m52757a(c5018j);
            }
        }
    }
}
