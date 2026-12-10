package lecho.lib.hellocharts.gesture;

import android.content.Context;
import android.os.SystemClock;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes12.dex */
public class ZoomerCompat {

    /* JADX INFO: renamed from: d */
    private float f183178d;

    /* JADX INFO: renamed from: e */
    private long f183179e;

    /* JADX INFO: renamed from: f */
    private float f183180f;

    /* JADX INFO: renamed from: c */
    private boolean f183177c = true;

    /* JADX INFO: renamed from: a */
    private Interpolator f183175a = new DecelerateInterpolator();

    /* JADX INFO: renamed from: b */
    private long f183176b = 200;

    public ZoomerCompat(Context context) {
    }

    /* JADX INFO: renamed from: a */
    public boolean m160874a() {
        if (this.f183177c) {
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f183179e;
        long j3 = this.f183176b;
        if (jElapsedRealtime >= j3) {
            this.f183177c = true;
            this.f183178d = this.f183180f;
            return false;
        }
        this.f183178d = this.f183180f * this.f183175a.getInterpolation((jElapsedRealtime * 1.0f) / j3);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m160875b(boolean z2) {
        this.f183177c = z2;
    }

    /* JADX INFO: renamed from: c */
    public float m160876c() {
        return this.f183178d;
    }

    /* JADX INFO: renamed from: d */
    public void m160877d(float f3) {
        this.f183179e = SystemClock.elapsedRealtime();
        this.f183180f = f3;
        this.f183177c = false;
        this.f183178d = 1.0f;
    }
}
