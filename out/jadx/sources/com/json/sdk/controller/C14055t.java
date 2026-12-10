package com.json.sdk.controller;

import android.app.Activity;
import android.media.AudioManager;
import com.json.C13582i9;
import com.json.C14176ve;
import com.json.mediationsdk.logger.IronLog;

/* JADX INFO: renamed from: com.ironsource.sdk.controller.t */
/* JADX INFO: loaded from: classes10.dex */
class C14055t {

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.t$a */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AudioManager f103294a;

        a(AudioManager audioManager) {
            this.f103294a = audioManager;
        }

        @Override // java.lang.Runnable
        public void run() {
            C14055t.m98029a(this.f103294a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.t$b */
    /* JADX INFO: loaded from: classes11.dex */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AudioManager f103295a;

        b(AudioManager audioManager) {
            this.f103295a = audioManager;
        }

        @Override // java.lang.Runnable
        public void run() {
            C14055t.m98033d(this.f103295a);
        }
    }

    C14055t() {
    }

    /* JADX INFO: renamed from: a */
    public static void m98028a(Activity activity) {
        C14176ve.f104298a.m98655b(new a((AudioManager) activity.getSystemService("audio")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m98029a(AudioManager audioManager) {
        try {
            audioManager.abandonAudioFocus(null);
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            IronLog.INTERNAL.error(th.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m98030b(Activity activity) {
        C14176ve.f104298a.m98655b(new b((AudioManager) activity.getSystemService("audio")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static void m98033d(AudioManager audioManager) {
        try {
            audioManager.requestAudioFocus(null, 3, 2);
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            IronLog.INTERNAL.error(th.toString());
        }
    }
}
