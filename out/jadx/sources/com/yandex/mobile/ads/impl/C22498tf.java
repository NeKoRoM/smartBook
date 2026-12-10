package com.yandex.mobile.ads.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tf */
/* JADX INFO: loaded from: classes7.dex */
final class C22498tf {

    /* JADX INFO: renamed from: a */
    private final Context f158754a;

    /* JADX INFO: renamed from: b */
    private final a f158755b;

    /* JADX INFO: renamed from: c */
    private boolean f158756c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tf$a */
    /* JADX INFO: loaded from: classes9.dex */
    private final class a extends BroadcastReceiver implements Runnable {

        /* JADX INFO: renamed from: b */
        private final b f158757b;

        /* JADX INFO: renamed from: c */
        private final Handler f158758c;

        public a(Handler handler, b bVar) {
            this.f158758c = handler;
            this.f158757b = bVar;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f158758c.post(this);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (C22498tf.this.f158756c) {
                ((y20.SurfaceHolderCallbackC22805b) this.f158757b).m143069c();
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tf$b */
    /* JADX INFO: loaded from: classes11.dex */
    public interface b {
    }

    public C22498tf(Context context, Handler handler, b bVar) {
        this.f158754a = context.getApplicationContext();
        this.f158755b = new a(handler, bVar);
    }

    /* JADX INFO: renamed from: a */
    public final void m141072a() {
        if (this.f158756c) {
            this.f158754a.unregisterReceiver(this.f158755b);
            this.f158756c = false;
        }
    }
}
