package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Handler;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
final class StreamVolumeManager {

    /* JADX INFO: renamed from: a */
    private final Handler f74209a;

    /* JADX INFO: renamed from: b */
    private final Listener f74210b;

    /* JADX INFO: renamed from: c */
    private final AudioManager f74211c;

    /* JADX INFO: renamed from: d */
    private int f74212d;

    /* JADX INFO: renamed from: e */
    private int f74213e;

    /* JADX INFO: renamed from: f */
    private boolean f74214f;

    public interface Listener {
        /* JADX INFO: renamed from: s */
        void mo67426s(int i3, boolean z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes14.dex */
    final class VolumeChangeReceiver extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ StreamVolumeManager f74215a;

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Handler handler = this.f74215a.f74209a;
            final StreamVolumeManager streamVolumeManager = this.f74215a;
            handler.post(new Runnable() { // from class: com.google.android.exoplayer2.p3
                @Override // java.lang.Runnable
                public final void run() {
                    StreamVolumeManager.m68244b(streamVolumeManager);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m68244b(StreamVolumeManager streamVolumeManager) {
        streamVolumeManager.m68247e();
    }

    /* JADX INFO: renamed from: c */
    private static boolean m68245c(AudioManager audioManager, int i3) {
        if (Util.f80617a >= 23) {
            return audioManager.isStreamMute(i3);
        }
        return m68246d(audioManager, i3) == 0;
    }

    /* JADX INFO: renamed from: d */
    private static int m68246d(AudioManager audioManager, int i3) {
        try {
            return audioManager.getStreamVolume(i3);
        } catch (RuntimeException e3) {
            Log.m73743j("StreamVolumeManager", "Could not retrieve stream volume for stream type " + i3, e3);
            return audioManager.getStreamMaxVolume(i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m68247e() {
        int iM68246d = m68246d(this.f74211c, this.f74212d);
        boolean zM68245c = m68245c(this.f74211c, this.f74212d);
        if (this.f74213e == iM68246d && this.f74214f == zM68245c) {
            return;
        }
        this.f74213e = iM68246d;
        this.f74214f = zM68245c;
        this.f74210b.mo67426s(iM68246d, zM68245c);
    }
}
