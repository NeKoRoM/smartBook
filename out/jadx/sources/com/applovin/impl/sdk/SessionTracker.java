package com.applovin.impl.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import com.applovin.impl.AbstractC4815p;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.C4207ba;
import com.applovin.impl.C5097sj;
import com.json.C14170v8;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes12.dex */
public class SessionTracker {
    public static final String ACTION_APPLICATION_PAUSED = "com.applovin.application_paused";
    public static final String ACTION_APPLICATION_RESUMED = "com.applovin.application_resumed";

    /* JADX INFO: renamed from: a */
    final C5018j f58121a;

    /* JADX INFO: renamed from: b */
    private final AtomicBoolean f58122b = new AtomicBoolean();

    /* JADX INFO: renamed from: c */
    private final AtomicBoolean f58123c = new AtomicBoolean();

    /* JADX INFO: renamed from: d */
    private final AtomicInteger f58124d = new AtomicInteger();

    /* JADX INFO: renamed from: e */
    private final AtomicLong f58125e = new AtomicLong();

    /* JADX INFO: renamed from: f */
    private final AtomicLong f58126f = new AtomicLong();

    /* JADX INFO: renamed from: g */
    private Date f58127g;

    /* JADX INFO: renamed from: h */
    private Date f58128h;

    /* JADX INFO: renamed from: com.applovin.impl.sdk.SessionTracker$a */
    class C4955a extends AbstractC4815p {
        C4955a() {
        }

        @Override // com.applovin.impl.AbstractC4815p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            super.onActivityResumed(activity);
            SessionTracker.this.m51601b();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.SessionTracker$b */
    /* JADX INFO: loaded from: classes3.dex */
    class ComponentCallbacks2C4956b implements ComponentCallbacks2 {
        ComponentCallbacks2C4956b() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i3) {
            SessionTracker.this.f58124d.set(i3);
            if (i3 == 20) {
                SessionTracker.this.m51598a();
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.SessionTracker$c */
    class C4957c extends BroadcastReceiver {
        C4957c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("android.intent.action.USER_PRESENT".equals(action)) {
                if (AbstractC5325yp.m54278g()) {
                    SessionTracker.this.m51601b();
                }
            } else if ("android.intent.action.SCREEN_OFF".equals(action)) {
                SessionTracker.this.m51598a();
            }
        }
    }

    SessionTracker(C5018j c5018j) {
        this.f58121a = c5018j;
        Application application = (Application) C5018j.m51984m();
        application.registerActivityLifecycleCallbacks(new C4955a());
        application.registerComponentCallbacks(new ComponentCallbacks2C4956b());
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        application.registerReceiver(new C4957c(), intentFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m51598a() {
        if (this.f58123c.compareAndSet(false, true)) {
            m51602c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m51601b() {
        if (this.f58123c.compareAndSet(true, false)) {
            m51604d();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m51602c() {
        this.f58121a.m52003I();
        if (C5030n.m52216a()) {
            this.f58121a.m52003I().m52227a("SessionTracker", "Application Paused");
        }
        this.f58125e.set(System.currentTimeMillis());
        AppLovinBroadcastManager.sendBroadcastSync(new Intent(ACTION_APPLICATION_PAUSED), null);
        if (this.f58122b.get()) {
            return;
        }
        boolean zBooleanValue = ((Boolean) this.f58121a.m52027a(C5097sj.f59074v3)).booleanValue();
        long millis = TimeUnit.MINUTES.toMillis(((Long) this.f58121a.m52027a(C5097sj.f59090x3)).longValue());
        if (this.f58127g == null || System.currentTimeMillis() - this.f58127g.getTime() >= millis) {
            this.f58121a.m52096z().trackEvent(C14170v8.h.f104171e0);
            if (zBooleanValue) {
                this.f58127g = new Date();
            }
        }
        if (zBooleanValue) {
            return;
        }
        this.f58127g = new Date();
    }

    /* JADX INFO: renamed from: d */
    private void m51604d() {
        this.f58121a.m52003I();
        if (C5030n.m52216a()) {
            this.f58121a.m52003I().m52227a("SessionTracker", "Application Resumed");
        }
        this.f58126f.set(System.currentTimeMillis());
        boolean zBooleanValue = ((Boolean) this.f58121a.m52027a(C5097sj.f59074v3)).booleanValue();
        long jLongValue = ((Long) this.f58121a.m52027a(C5097sj.f59082w3)).longValue();
        AppLovinBroadcastManager.sendBroadcastSync(new Intent(ACTION_APPLICATION_RESUMED), null);
        if (this.f58122b.getAndSet(false)) {
            return;
        }
        long millis = TimeUnit.MINUTES.toMillis(jLongValue);
        if (this.f58128h == null || System.currentTimeMillis() - this.f58128h.getTime() >= millis) {
            this.f58121a.m52096z().trackEvent("resumed");
            if (zBooleanValue) {
                this.f58128h = new Date();
            }
        }
        if (!zBooleanValue) {
            this.f58128h = new Date();
        }
        this.f58121a.m51996C().m46810c(C4207ba.f53313p);
    }

    public long getAppEnteredBackgroundTimeMillis() {
        return this.f58125e.get();
    }

    public long getAppEnteredForegroundTimeMillis() {
        return this.f58126f.get();
    }

    public int getLastTrimMemoryLevel() {
        return this.f58124d.get();
    }

    public boolean isApplicationPaused() {
        return this.f58123c.get();
    }

    public void pauseForClick() {
        this.f58122b.set(true);
    }

    public void resumeForClick() {
        this.f58122b.set(false);
    }
}
