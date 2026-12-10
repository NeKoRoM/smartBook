package com.applovin.impl;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.SessionTracker;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.applovin.impl.hr */
/* JADX INFO: loaded from: classes9.dex */
public class C4447hr {

    /* JADX INFO: renamed from: f */
    private static final Set f55001f = new HashSet();

    /* JADX INFO: renamed from: a */
    private final boolean f55002a;

    /* JADX INFO: renamed from: b */
    private final C5018j f55003b;

    /* JADX INFO: renamed from: c */
    private Runnable f55004c;

    /* JADX INFO: renamed from: d */
    private final Object f55005d = new Object();

    /* JADX INFO: renamed from: e */
    private final Timer f55006e;

    /* JADX INFO: renamed from: com.applovin.impl.hr$a */
    /* JADX INFO: loaded from: classes10.dex */
    class a extends TimerTask {

        /* JADX INFO: renamed from: com.applovin.impl.hr$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes11.dex */
        class C28233a implements AppLovinBroadcastManager.Receiver {
            C28233a() {
            }

            @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
            public void onReceive(Intent intent, Map map) {
                AppLovinBroadcastManager.unregisterReceiver(this);
                C4447hr.this.m48608c();
            }
        }

        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (!C4447hr.this.f55003b.m52055e0().isApplicationPaused() || C4447hr.this.f55002a) {
                C4447hr.this.m48608c();
            } else {
                AppLovinBroadcastManager.registerReceiver(new C28233a(), new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
            }
        }
    }

    private C4447hr(long j3, boolean z2, C5018j c5018j, Runnable runnable) {
        Timer timer = new Timer();
        this.f55006e = timer;
        if (j3 < 0) {
            throw new IllegalArgumentException("Cannot create wall clock timer. Invalid timer length: " + j3);
        }
        if (c5018j == null) {
            throw new IllegalArgumentException("Cannot create wall clock timer. Sdk is null");
        }
        if (runnable == null) {
            throw new IllegalArgumentException("Cannot create wall clock timer. Runnable is null.");
        }
        this.f55002a = z2;
        this.f55003b = c5018j;
        this.f55004c = runnable;
        f55001f.add(this);
        timer.schedule(m48606b(), j3);
    }

    /* JADX INFO: renamed from: a */
    public static C4447hr m48604a(long j3, boolean z2, C5018j c5018j, Runnable runnable) {
        return new C4447hr(j3, z2, c5018j, runnable);
    }

    /* JADX INFO: renamed from: b */
    private TimerTask m48606b() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m48608c() {
        Runnable runnable = this.f55004c;
        if (runnable != null) {
            runnable.run();
            m48610a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m48610a() {
        synchronized (this.f55005d) {
            this.f55006e.cancel();
            this.f55004c = null;
            f55001f.remove(this);
        }
    }
}
