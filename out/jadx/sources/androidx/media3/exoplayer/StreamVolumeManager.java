package androidx.media3.exoplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes4.dex */
final class StreamVolumeManager {

    /* JADX INFO: renamed from: a */
    private final Context f40819a;

    /* JADX INFO: renamed from: b */
    private final Handler f40820b;

    /* JADX INFO: renamed from: c */
    private final Listener f40821c;

    /* JADX INFO: renamed from: d */
    private final AudioManager f40822d;

    /* JADX INFO: renamed from: e */
    private VolumeChangeReceiver f40823e;

    /* JADX INFO: renamed from: f */
    private int f40824f;

    /* JADX INFO: renamed from: g */
    private int f40825g;

    /* JADX INFO: renamed from: h */
    private boolean f40826h;

    /* JADX INFO: loaded from: classes3.dex */
    public interface Listener {
        /* JADX INFO: renamed from: B */
        void mo33666B(int i3);

        /* JADX INFO: renamed from: s */
        void mo33684s(int i3, boolean z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes9.dex */
    final class VolumeChangeReceiver extends BroadcastReceiver {
        private VolumeChangeReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Handler handler = StreamVolumeManager.this.f40820b;
            final StreamVolumeManager streamVolumeManager = StreamVolumeManager.this;
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.u1
                @Override // java.lang.Runnable
                public final void run() {
                    StreamVolumeManager.m34036b(streamVolumeManager);
                }
            });
        }
    }

    public StreamVolumeManager(Context context, Handler handler, Listener listener) {
        Context applicationContext = context.getApplicationContext();
        this.f40819a = applicationContext;
        this.f40820b = handler;
        this.f40821c = listener;
        AudioManager audioManager = (AudioManager) Assertions.m32648i((AudioManager) applicationContext.getSystemService("audio"));
        this.f40822d = audioManager;
        this.f40824f = 3;
        this.f40825g = m34038f(audioManager, 3);
        this.f40826h = m34037e(audioManager, this.f40824f);
        VolumeChangeReceiver volumeChangeReceiver = new VolumeChangeReceiver();
        try {
            applicationContext.registerReceiver(volumeChangeReceiver, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f40823e = volumeChangeReceiver;
        } catch (RuntimeException e3) {
            Log.m32768j("StreamVolumeManager", "Error registering stream volume receiver", e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m34036b(StreamVolumeManager streamVolumeManager) {
        streamVolumeManager.m34039i();
    }

    /* JADX INFO: renamed from: e */
    private static boolean m34037e(AudioManager audioManager, int i3) {
        if (Util.f39943a >= 23) {
            return audioManager.isStreamMute(i3);
        }
        return m34038f(audioManager, i3) == 0;
    }

    /* JADX INFO: renamed from: f */
    private static int m34038f(AudioManager audioManager, int i3) {
        try {
            return audioManager.getStreamVolume(i3);
        } catch (RuntimeException e3) {
            Log.m32768j("StreamVolumeManager", "Could not retrieve stream volume for stream type " + i3, e3);
            return audioManager.getStreamMaxVolume(i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m34039i() {
        int iM34038f = m34038f(this.f40822d, this.f40824f);
        boolean zM34037e = m34037e(this.f40822d, this.f40824f);
        if (this.f40825g == iM34038f && this.f40826h == zM34037e) {
            return;
        }
        this.f40825g = iM34038f;
        this.f40826h = zM34037e;
        this.f40821c.mo33684s(iM34038f, zM34037e);
    }

    /* JADX INFO: renamed from: c */
    public int m34040c() {
        return this.f40822d.getStreamMaxVolume(this.f40824f);
    }

    /* JADX INFO: renamed from: d */
    public int m34041d() {
        if (Util.f39943a >= 28) {
            return this.f40822d.getStreamMinVolume(this.f40824f);
        }
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public void m34042g() {
        VolumeChangeReceiver volumeChangeReceiver = this.f40823e;
        if (volumeChangeReceiver != null) {
            try {
                this.f40819a.unregisterReceiver(volumeChangeReceiver);
            } catch (RuntimeException e3) {
                Log.m32768j("StreamVolumeManager", "Error unregistering stream volume receiver", e3);
            }
            this.f40823e = null;
        }
    }

    /* JADX INFO: renamed from: h */
    public void m34043h(int i3) {
        if (this.f40824f == i3) {
            return;
        }
        this.f40824f = i3;
        m34039i();
        this.f40821c.mo33666B(i3);
    }
}
