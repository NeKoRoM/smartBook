package com.google.firebase.perf.application;

import android.app.Activity;
import android.os.Build;
import android.util.SparseIntArray;
import androidx.core.app.FrameMetricsAggregator;
import androidx.fragment.app.Fragment;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.metrics.FrameMetricsCalculator;
import com.google.firebase.perf.util.Optional;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class FrameMetricsRecorder {

    /* JADX INFO: renamed from: e */
    private static final AndroidLogger f91419e = AndroidLogger.m85770e();

    /* JADX INFO: renamed from: a */
    private final Activity f91420a;

    /* JADX INFO: renamed from: b */
    private final FrameMetricsAggregator f91421b;

    /* JADX INFO: renamed from: c */
    private final Map f91422c;

    /* JADX INFO: renamed from: d */
    private boolean f91423d;

    public FrameMetricsRecorder(Activity activity) {
        this(activity, new FrameMetricsAggregator(), new HashMap());
    }

    FrameMetricsRecorder(Activity activity, FrameMetricsAggregator frameMetricsAggregator, Map map) {
        this.f91423d = false;
        this.f91420a = activity;
        this.f91421b = frameMetricsAggregator;
        this.f91422c = map;
    }

    /* JADX INFO: renamed from: a */
    static boolean m85623a() {
        return true;
    }

    /* JADX INFO: renamed from: b */
    private Optional m85624b() {
        if (!this.f91423d) {
            f91419e.m85771a("No recording has been started.");
            return Optional.m86073a();
        }
        SparseIntArray[] sparseIntArrayArrM26421b = this.f91421b.m26421b();
        if (sparseIntArrayArrM26421b == null) {
            f91419e.m85771a("FrameMetricsAggregator.mMetrics is uninitialized.");
            return Optional.m86073a();
        }
        if (sparseIntArrayArrM26421b[0] != null) {
            return Optional.m86075e(FrameMetricsCalculator.m85817a(sparseIntArrayArrM26421b));
        }
        f91419e.m85771a("FrameMetricsAggregator.mMetrics[TOTAL_INDEX] is uninitialized.");
        return Optional.m86073a();
    }

    /* JADX INFO: renamed from: c */
    public void m85625c() {
        if (this.f91423d) {
            f91419e.m85772b("FrameMetricsAggregator is already recording %s", this.f91420a.getClass().getSimpleName());
        } else {
            this.f91421b.m26420a(this.f91420a);
            this.f91423d = true;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m85626d(Fragment fragment) {
        if (!this.f91423d) {
            f91419e.m85771a("Cannot start sub-recording because FrameMetricsAggregator is not recording");
            return;
        }
        if (this.f91422c.containsKey(fragment)) {
            f91419e.m85772b("Cannot start sub-recording because one is already ongoing with the key %s", fragment.getClass().getSimpleName());
            return;
        }
        Optional optionalM85624b = m85624b();
        if (optionalM85624b.m86077d()) {
            this.f91422c.put(fragment, (FrameMetricsCalculator.PerfFrameMetrics) optionalM85624b.m86076c());
        } else {
            f91419e.m85772b("startFragment(%s): snapshot() failed", fragment.getClass().getSimpleName());
        }
    }

    /* JADX INFO: renamed from: e */
    public Optional m85627e() {
        if (!this.f91423d) {
            f91419e.m85771a("Cannot stop because no recording was started");
            return Optional.m86073a();
        }
        if (!this.f91422c.isEmpty()) {
            f91419e.m85771a("Sub-recordings are still ongoing! Sub-recordings should be stopped first before stopping Activity screen trace.");
            this.f91422c.clear();
        }
        Optional optionalM85624b = m85624b();
        try {
            this.f91421b.m26422c(this.f91420a);
        } catch (IllegalArgumentException | NullPointerException e3) {
            if ((e3 instanceof NullPointerException) && Build.VERSION.SDK_INT > 28) {
                throw e3;
            }
            f91419e.m85780k("View not hardware accelerated. Unable to collect FrameMetrics. %s", e3.toString());
            optionalM85624b = Optional.m86073a();
        }
        this.f91421b.m26423d();
        this.f91423d = false;
        return optionalM85624b;
    }

    /* JADX INFO: renamed from: f */
    public Optional m85628f(Fragment fragment) {
        if (!this.f91423d) {
            f91419e.m85771a("Cannot stop sub-recording because FrameMetricsAggregator is not recording");
            return Optional.m86073a();
        }
        if (!this.f91422c.containsKey(fragment)) {
            f91419e.m85772b("Sub-recording associated with key %s was not started or does not exist", fragment.getClass().getSimpleName());
            return Optional.m86073a();
        }
        FrameMetricsCalculator.PerfFrameMetrics perfFrameMetrics = (FrameMetricsCalculator.PerfFrameMetrics) this.f91422c.remove(fragment);
        Optional optionalM85624b = m85624b();
        if (optionalM85624b.m86077d()) {
            return Optional.m86075e(((FrameMetricsCalculator.PerfFrameMetrics) optionalM85624b.m86076c()).m85818a(perfFrameMetrics));
        }
        f91419e.m85772b("stopFragment(%s): snapshot() failed", fragment.getClass().getSimpleName());
        return Optional.m86073a();
    }
}
