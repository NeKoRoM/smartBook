package androidx.media3.exoplayer;

import android.content.Context;
import android.os.PowerManager;
import androidx.media3.common.util.Log;

/* JADX INFO: loaded from: classes5.dex */
final class WakeLockManager {

    /* JADX INFO: renamed from: a */
    private final PowerManager f40828a;

    /* JADX INFO: renamed from: b */
    private PowerManager.WakeLock f40829b;

    /* JADX INFO: renamed from: c */
    private boolean f40830c;

    /* JADX INFO: renamed from: d */
    private boolean f40831d;

    public WakeLockManager(Context context) {
        this.f40828a = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    /* JADX INFO: renamed from: c */
    private void m34046c() {
        PowerManager.WakeLock wakeLock = this.f40829b;
        if (wakeLock == null) {
            return;
        }
        if (this.f40830c && this.f40831d) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34047a(boolean z2) {
        if (z2 && this.f40829b == null) {
            PowerManager powerManager = this.f40828a;
            if (powerManager == null) {
                Log.m32767i("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            } else {
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.f40829b = wakeLockNewWakeLock;
                wakeLockNewWakeLock.setReferenceCounted(false);
            }
        }
        this.f40830c = z2;
        m34046c();
    }

    /* JADX INFO: renamed from: b */
    public void m34048b(boolean z2) {
        this.f40831d = z2;
        m34046c();
    }
}
