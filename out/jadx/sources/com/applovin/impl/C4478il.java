package com.applovin.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: renamed from: com.applovin.impl.il */
/* JADX INFO: loaded from: classes.dex */
final class C4478il {

    /* JADX INFO: renamed from: a */
    private final Context f55275a;

    /* JADX INFO: renamed from: b */
    private final Handler f55276b;

    /* JADX INFO: renamed from: c */
    private final b f55277c;

    /* JADX INFO: renamed from: d */
    private final AudioManager f55278d;

    /* JADX INFO: renamed from: e */
    private c f55279e;

    /* JADX INFO: renamed from: f */
    private int f55280f;

    /* JADX INFO: renamed from: g */
    private int f55281g;

    /* JADX INFO: renamed from: h */
    private boolean f55282h;

    /* JADX INFO: renamed from: com.applovin.impl.il$b */
    /* JADX INFO: loaded from: classes14.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo46934a(int i3, boolean z2);

        /* JADX INFO: renamed from: d */
        void mo46960d(int i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.il$c */
    /* JADX INFO: loaded from: classes8.dex */
    final class c extends BroadcastReceiver {
        private c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Handler handler = C4478il.this.f55276b;
            final C4478il c4478il = C4478il.this;
            handler.post(new Runnable() { // from class: com.applovin.impl.ny
                @Override // java.lang.Runnable
                public final void run() {
                    c4478il.m48843d();
                }
            });
        }
    }

    public C4478il(Context context, Handler handler, b bVar) {
        Context applicationContext = context.getApplicationContext();
        this.f55275a = applicationContext;
        this.f55276b = handler;
        this.f55277c = bVar;
        AudioManager audioManager = (AudioManager) AbstractC4198b1.m46368b((AudioManager) applicationContext.getSystemService("audio"));
        this.f55278d = audioManager;
        this.f55280f = 3;
        this.f55281g = m48841b(audioManager, 3);
        this.f55282h = m48840a(audioManager, this.f55280f);
        c cVar = new c();
        try {
            applicationContext.registerReceiver(cVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f55279e = cVar;
        } catch (RuntimeException e3) {
            AbstractC4791oc.m50451c("StreamVolumeManager", "Error registering stream volume receiver", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m48840a(AudioManager audioManager, int i3) {
        if (AbstractC5288xp.f60487a >= 23) {
            return audioManager.isStreamMute(i3);
        }
        return m48841b(audioManager, i3) == 0;
    }

    /* JADX INFO: renamed from: b */
    private static int m48841b(AudioManager audioManager, int i3) {
        try {
            return audioManager.getStreamVolume(i3);
        } catch (RuntimeException e3) {
            AbstractC4791oc.m50451c("StreamVolumeManager", "Could not retrieve stream volume for stream type " + i3, e3);
            return audioManager.getStreamMaxVolume(i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m48843d() {
        int iM48841b = m48841b(this.f55278d, this.f55280f);
        boolean zM48840a = m48840a(this.f55278d, this.f55280f);
        if (this.f55281g == iM48841b && this.f55282h == zM48840a) {
            return;
        }
        this.f55281g = iM48841b;
        this.f55282h = zM48840a;
        this.f55277c.mo46934a(iM48841b, zM48840a);
    }

    /* JADX INFO: renamed from: a */
    public int m48844a() {
        return this.f55278d.getStreamMaxVolume(this.f55280f);
    }

    /* JADX INFO: renamed from: a */
    public void m48845a(int i3) {
        if (this.f55280f == i3) {
            return;
        }
        this.f55280f = i3;
        m48843d();
        this.f55277c.mo46960d(i3);
    }

    /* JADX INFO: renamed from: b */
    public int m48846b() {
        if (AbstractC5288xp.f60487a >= 28) {
            return this.f55278d.getStreamMinVolume(this.f55280f);
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public void m48847c() {
        c cVar = this.f55279e;
        if (cVar != null) {
            try {
                this.f55275a.unregisterReceiver(cVar);
            } catch (RuntimeException e3) {
                AbstractC4791oc.m50451c("StreamVolumeManager", "Error unregistering stream volume receiver", e3);
            }
            this.f55279e = null;
        }
    }
}
