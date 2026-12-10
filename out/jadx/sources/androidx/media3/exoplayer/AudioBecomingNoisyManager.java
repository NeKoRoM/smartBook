package androidx.media3.exoplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: loaded from: classes4.dex */
final class AudioBecomingNoisyManager {

    /* JADX INFO: renamed from: a */
    private final Context f40363a;

    /* JADX INFO: renamed from: b */
    private final AudioBecomingNoisyReceiver f40364b;

    /* JADX INFO: renamed from: c */
    private boolean f40365c;

    /* JADX INFO: loaded from: classes7.dex */
    private final class AudioBecomingNoisyReceiver extends BroadcastReceiver implements Runnable {

        /* JADX INFO: renamed from: b */
        private final EventListener f40366b;

        /* JADX INFO: renamed from: c */
        private final Handler f40367c;

        public AudioBecomingNoisyReceiver(Handler handler, EventListener eventListener) {
            this.f40367c = handler;
            this.f40366b = eventListener;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f40367c.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AudioBecomingNoisyManager.this.f40365c) {
                this.f40366b.mo33409l();
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface EventListener {
        /* JADX INFO: renamed from: l */
        void mo33409l();
    }

    public AudioBecomingNoisyManager(Context context, Handler handler, EventListener eventListener) {
        this.f40363a = context.getApplicationContext();
        this.f40364b = new AudioBecomingNoisyReceiver(handler, eventListener);
    }

    /* JADX INFO: renamed from: b */
    public void m33408b(boolean z2) {
        if (z2 && !this.f40365c) {
            this.f40363a.registerReceiver(this.f40364b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.f40365c = true;
        } else {
            if (z2 || !this.f40365c) {
                return;
            }
            this.f40363a.unregisterReceiver(this.f40364b);
            this.f40365c = false;
        }
    }
}
