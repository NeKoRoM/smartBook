package com.applovin.impl.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.applovin.impl.sdk.h */
/* JADX INFO: loaded from: classes2.dex */
public class C5012h extends BroadcastReceiver implements AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: i */
    public static int f58269i = -1;

    /* JADX INFO: renamed from: a */
    private final AudioManager f58270a;

    /* JADX INFO: renamed from: b */
    private final Context f58271b;

    /* JADX INFO: renamed from: c */
    private final C5018j f58272c;

    /* JADX INFO: renamed from: d */
    private final Set f58273d = new HashSet();

    /* JADX INFO: renamed from: f */
    private final Object f58274f = new Object();

    /* JADX INFO: renamed from: g */
    private boolean f58275g;

    /* JADX INFO: renamed from: h */
    private int f58276h;

    /* JADX INFO: renamed from: com.applovin.impl.sdk.h$a */
    /* JADX INFO: loaded from: classes.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo50436a(int i3);
    }

    C5012h(C5018j c5018j) {
        this.f58272c = c5018j;
        Context contextM51984m = C5018j.m51984m();
        this.f58271b = contextM51984m;
        this.f58270a = (AudioManager) contextM51984m.getSystemService("audio");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m51908a(int i3) {
        return i3 == 0 || i3 == 1;
    }

    /* JADX INFO: renamed from: b */
    private void m51909b() {
        this.f58272c.m52003I();
        if (C5030n.m52216a()) {
            this.f58272c.m52003I().m52227a("AudioSessionManager", "Observing ringer mode...");
        }
        this.f58276h = f58269i;
        this.f58271b.registerReceiver(this, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    /* JADX INFO: renamed from: b */
    private void m51910b(final int i3) {
        if (this.f58275g) {
            return;
        }
        this.f58272c.m52003I();
        if (C5030n.m52216a()) {
            this.f58272c.m52003I().m52227a("AudioSessionManager", "Ringer mode is " + i3);
        }
        synchronized (this.f58274f) {
            try {
                for (final a aVar : this.f58273d) {
                    AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.i0
                        @Override // java.lang.Runnable
                        public final void run() {
                            aVar.mo50436a(i3);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m51912c() {
        this.f58272c.m52003I();
        if (C5030n.m52216a()) {
            this.f58272c.m52003I().m52227a("AudioSessionManager", "Stopping observation of mute switch state...");
        }
        this.f58271b.unregisterReceiver(this);
        AppLovinBroadcastManager.unregisterReceiver(this);
    }

    /* JADX INFO: renamed from: a */
    public int m51913a() {
        return this.f58270a.getRingerMode();
    }

    /* JADX INFO: renamed from: a */
    public void m51914a(a aVar) {
        synchronized (this.f58274f) {
            try {
                if (this.f58273d.contains(aVar)) {
                    return;
                }
                this.f58273d.add(aVar);
                if (this.f58273d.size() == 1) {
                    m51909b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m51915b(a aVar) {
        synchronized (this.f58274f) {
            try {
                if (this.f58273d.contains(aVar)) {
                    this.f58273d.remove(aVar);
                    if (this.f58273d.isEmpty()) {
                        m51912c();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.media.RINGER_MODE_CHANGED".equals(intent.getAction())) {
            m51910b(this.f58270a.getRingerMode());
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            this.f58275g = true;
            this.f58276h = this.f58270a.getRingerMode();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            this.f58275g = false;
            if (this.f58276h != this.f58270a.getRingerMode()) {
                this.f58276h = f58269i;
                m51910b(this.f58270a.getRingerMode());
            }
        }
    }
}
