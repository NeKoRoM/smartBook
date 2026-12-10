package com.applovin.impl;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.SessionTracker;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.applovin.impl.x1 */
/* JADX INFO: loaded from: classes2.dex */
public class C5264x1 implements AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: c */
    private static final Set f60201c = new HashSet();

    /* JADX INFO: renamed from: a */
    private final C4407go f60202a;

    /* JADX INFO: renamed from: b */
    private final C5018j f60203b;

    private C5264x1(long j3, final boolean z2, C5018j c5018j, final Runnable runnable) {
        this.f60202a = C4407go.m48315a(j3, z2, c5018j, new Runnable() { // from class: com.applovin.impl.y80
            @Override // java.lang.Runnable
            public final void run() {
                this.f60635b.m53666a(z2, runnable);
            }
        });
        this.f60203b = c5018j;
        f60201c.add(this);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    /* JADX INFO: renamed from: a */
    public static C5264x1 m53663a(long j3, C5018j c5018j, Runnable runnable) {
        return m53664a(j3, false, c5018j, runnable);
    }

    /* JADX INFO: renamed from: a */
    public static C5264x1 m53664a(long j3, boolean z2, C5018j c5018j, Runnable runnable) {
        return new C5264x1(j3, z2, c5018j, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m53666a(boolean z2, Runnable runnable) {
        if (!z2) {
            m53667a();
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m53667a() {
        this.f60202a.m48325a();
        AppLovinBroadcastManager.unregisterReceiver(this);
        f60201c.remove(this);
    }

    /* JADX INFO: renamed from: b */
    public long m53668b() {
        return this.f60202a.m48326c();
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            this.f60202a.m48327d();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            this.f60202a.m48328e();
        }
    }
}
