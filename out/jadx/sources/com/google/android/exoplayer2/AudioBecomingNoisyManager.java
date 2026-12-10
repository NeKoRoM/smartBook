package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
final class AudioBecomingNoisyManager {

    /* JADX INFO: renamed from: a */
    private boolean f73309a;

    /* JADX INFO: loaded from: classes6.dex */
    private final class AudioBecomingNoisyReceiver extends BroadcastReceiver implements Runnable {

        /* JADX INFO: renamed from: b */
        private final EventListener f73310b;

        /* JADX INFO: renamed from: c */
        private final Handler f73311c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ AudioBecomingNoisyManager f73312d;

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f73311c.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f73312d.f73309a) {
                this.f73310b.mo67168l();
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public interface EventListener {
        /* JADX INFO: renamed from: l */
        void mo67168l();
    }
}
