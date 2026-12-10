package com.applovin.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: renamed from: com.applovin.impl.m1 */
/* JADX INFO: loaded from: classes2.dex */
final class C4605m1 {

    /* JADX INFO: renamed from: a */
    private final Context f56204a;

    /* JADX INFO: renamed from: b */
    private final a f56205b;

    /* JADX INFO: renamed from: c */
    private boolean f56206c;

    /* JADX INFO: renamed from: com.applovin.impl.m1$a */
    /* JADX INFO: loaded from: classes13.dex */
    private final class a extends BroadcastReceiver implements Runnable {

        /* JADX INFO: renamed from: a */
        private final b f56207a;

        /* JADX INFO: renamed from: b */
        private final Handler f56208b;

        public a(Handler handler, b bVar) {
            this.f56208b = handler;
            this.f56207a = bVar;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f56208b.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C4605m1.this.f56206c) {
                this.f56207a.mo46957c();
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.m1$b */
    /* JADX INFO: loaded from: classes10.dex */
    public interface b {
        /* JADX INFO: renamed from: c */
        void mo46957c();
    }

    public C4605m1(Context context, Handler handler, b bVar) {
        this.f56204a = context.getApplicationContext();
        this.f56205b = new a(handler, bVar);
    }

    /* JADX INFO: renamed from: a */
    public void m49623a(boolean z2) {
        if (z2 && !this.f56206c) {
            this.f56204a.registerReceiver(this.f56205b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.f56206c = true;
        } else {
            if (z2 || !this.f56206c) {
                return;
            }
            this.f56204a.unregisterReceiver(this.f56205b);
            this.f56206c = false;
        }
    }
}
