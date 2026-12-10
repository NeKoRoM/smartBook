package com.yandex.mobile.ads.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class xv1 {

    /* JADX INFO: renamed from: a */
    private final Context f161073a;

    /* JADX INFO: renamed from: b */
    private final Handler f161074b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC22787a f161075c;

    /* JADX INFO: renamed from: d */
    private final AudioManager f161076d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private C22788b f161077e;

    /* JADX INFO: renamed from: f */
    private int f161078f;

    /* JADX INFO: renamed from: g */
    private int f161079g;

    /* JADX INFO: renamed from: h */
    private boolean f161080h;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xv1$a */
    /* JADX INFO: loaded from: classes7.dex */
    public interface InterfaceC22787a {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xv1$b */
    /* JADX INFO: loaded from: classes2.dex */
    final class C22788b extends BroadcastReceiver {
        private C22788b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static void m142863a(xv1 xv1Var) {
            int iM142849b = xv1.m142849b(xv1Var.f161076d, xv1Var.f161078f);
            boolean zM142848a = xv1.m142848a(xv1Var.f161076d, xv1Var.f161078f);
            if (xv1Var.f161079g == iM142849b && xv1Var.f161080h == zM142848a) {
                return;
            }
            xv1Var.f161079g = iM142849b;
            xv1Var.f161080h = zM142848a;
            ((y20.SurfaceHolderCallbackC22805b) xv1Var.f161075c).m143064a(zM142848a, iM142849b);
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            final xv1 xv1Var = xv1.this;
            xv1Var.f161074b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.ax2
                @Override // java.lang.Runnable
                public final void run() {
                    xv1.C22788b.m142863a(xv1Var);
                }
            });
        }
    }

    public xv1(Context context, Handler handler, InterfaceC22787a interfaceC22787a) {
        Context applicationContext = context.getApplicationContext();
        this.f161073a = applicationContext;
        this.f161074b = handler;
        this.f161075c = interfaceC22787a;
        AudioManager audioManager = (AudioManager) C21988le.m138526a((AudioManager) applicationContext.getSystemService("audio"));
        this.f161076d = audioManager;
        this.f161078f = 3;
        this.f161079g = m142849b(audioManager, 3);
        this.f161080h = m142848a(audioManager, this.f161078f);
        C22788b c22788b = new C22788b();
        try {
            applicationContext.registerReceiver(c22788b, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f161077e = c22788b;
        } catch (RuntimeException e3) {
            oo0.m139504b("StreamVolumeManager", "Error registering stream volume receiver", e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static boolean m142848a(AudioManager audioManager, int i3) {
        if (u12.f159069a >= 23) {
            return audioManager.isStreamMute(i3);
        }
        return m142849b(audioManager, i3) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static int m142849b(AudioManager audioManager, int i3) {
        try {
            return audioManager.getStreamVolume(i3);
        } catch (RuntimeException e3) {
            oo0.m139504b("StreamVolumeManager", "Could not retrieve stream volume for stream type " + i3, e3);
            return audioManager.getStreamMaxVolume(i3);
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m142859a() {
        return this.f161076d.getStreamMaxVolume(this.f161078f);
    }

    /* JADX INFO: renamed from: a */
    public final void m142860a(int i3) {
        if (this.f161078f == i3) {
            return;
        }
        this.f161078f = i3;
        int iM142849b = m142849b(this.f161076d, i3);
        boolean zM142848a = m142848a(this.f161076d, this.f161078f);
        if (this.f161079g != iM142849b || this.f161080h != zM142848a) {
            this.f161079g = iM142849b;
            this.f161080h = zM142848a;
            ((y20.SurfaceHolderCallbackC22805b) this.f161075c).m143064a(zM142848a, iM142849b);
        }
        ((y20.SurfaceHolderCallbackC22805b) this.f161075c).m143070d();
    }

    /* JADX INFO: renamed from: b */
    public final int m142861b() {
        if (u12.f159069a >= 28) {
            return this.f161076d.getStreamMinVolume(this.f161078f);
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public final void m142862c() {
        C22788b c22788b = this.f161077e;
        if (c22788b != null) {
            try {
                this.f161073a.unregisterReceiver(c22788b);
            } catch (RuntimeException e3) {
                oo0.m139504b("StreamVolumeManager", "Error unregistering stream volume receiver", e3);
            }
            this.f161077e = null;
        }
    }
}
