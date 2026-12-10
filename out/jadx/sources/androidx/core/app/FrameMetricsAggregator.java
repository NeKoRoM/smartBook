package androidx.core.app;

import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes9.dex */
public class FrameMetricsAggregator {

    /* JADX INFO: renamed from: a */
    private final FrameMetricsBaseImpl f35129a;

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    private static class FrameMetricsApi24Impl extends FrameMetricsBaseImpl {

        /* JADX INFO: renamed from: e */
        private static HandlerThread f35130e;

        /* JADX INFO: renamed from: f */
        private static Handler f35131f;

        /* JADX INFO: renamed from: a */
        int f35132a;

        /* JADX INFO: renamed from: b */
        SparseIntArray[] f35133b = new SparseIntArray[9];

        /* JADX INFO: renamed from: c */
        private final ArrayList f35134c = new ArrayList();

        /* JADX INFO: renamed from: d */
        Window.OnFrameMetricsAvailableListener f35135d = new Window.OnFrameMetricsAvailableListener() { // from class: androidx.core.app.FrameMetricsAggregator.FrameMetricsApi24Impl.1
            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i3) {
                FrameMetricsApi24Impl frameMetricsApi24Impl = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl.f35132a & 1) != 0) {
                    frameMetricsApi24Impl.m26428e(frameMetricsApi24Impl.f35133b[0], frameMetrics.getMetric(8));
                }
                FrameMetricsApi24Impl frameMetricsApi24Impl2 = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl2.f35132a & 2) != 0) {
                    frameMetricsApi24Impl2.m26428e(frameMetricsApi24Impl2.f35133b[1], frameMetrics.getMetric(1));
                }
                FrameMetricsApi24Impl frameMetricsApi24Impl3 = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl3.f35132a & 4) != 0) {
                    frameMetricsApi24Impl3.m26428e(frameMetricsApi24Impl3.f35133b[2], frameMetrics.getMetric(3));
                }
                FrameMetricsApi24Impl frameMetricsApi24Impl4 = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl4.f35132a & 8) != 0) {
                    frameMetricsApi24Impl4.m26428e(frameMetricsApi24Impl4.f35133b[3], frameMetrics.getMetric(4));
                }
                FrameMetricsApi24Impl frameMetricsApi24Impl5 = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl5.f35132a & 16) != 0) {
                    frameMetricsApi24Impl5.m26428e(frameMetricsApi24Impl5.f35133b[4], frameMetrics.getMetric(5));
                }
                FrameMetricsApi24Impl frameMetricsApi24Impl6 = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl6.f35132a & 64) != 0) {
                    frameMetricsApi24Impl6.m26428e(frameMetricsApi24Impl6.f35133b[6], frameMetrics.getMetric(7));
                }
                FrameMetricsApi24Impl frameMetricsApi24Impl7 = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl7.f35132a & 32) != 0) {
                    frameMetricsApi24Impl7.m26428e(frameMetricsApi24Impl7.f35133b[5], frameMetrics.getMetric(6));
                }
                FrameMetricsApi24Impl frameMetricsApi24Impl8 = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl8.f35132a & 128) != 0) {
                    frameMetricsApi24Impl8.m26428e(frameMetricsApi24Impl8.f35133b[7], frameMetrics.getMetric(0));
                }
                FrameMetricsApi24Impl frameMetricsApi24Impl9 = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl9.f35132a & 256) != 0) {
                    frameMetricsApi24Impl9.m26428e(frameMetricsApi24Impl9.f35133b[8], frameMetrics.getMetric(2));
                }
            }
        };

        FrameMetricsApi24Impl(int i3) {
            this.f35132a = i3;
        }

        @Override // androidx.core.app.FrameMetricsAggregator.FrameMetricsBaseImpl
        /* JADX INFO: renamed from: a */
        public void mo26424a(Activity activity) {
            if (f35130e == null) {
                HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
                f35130e = handlerThread;
                handlerThread.start();
                f35131f = new Handler(f35130e.getLooper());
            }
            for (int i3 = 0; i3 <= 8; i3++) {
                SparseIntArray[] sparseIntArrayArr = this.f35133b;
                if (sparseIntArrayArr[i3] == null && (this.f35132a & (1 << i3)) != 0) {
                    sparseIntArrayArr[i3] = new SparseIntArray();
                }
            }
            activity.getWindow().addOnFrameMetricsAvailableListener(this.f35135d, f35131f);
            this.f35134c.add(new WeakReference(activity));
        }

        @Override // androidx.core.app.FrameMetricsAggregator.FrameMetricsBaseImpl
        /* JADX INFO: renamed from: b */
        public SparseIntArray[] mo26425b() {
            return this.f35133b;
        }

        @Override // androidx.core.app.FrameMetricsAggregator.FrameMetricsBaseImpl
        /* JADX INFO: renamed from: c */
        public SparseIntArray[] mo26426c(Activity activity) {
            for (WeakReference weakReference : this.f35134c) {
                if (weakReference.get() == activity) {
                    this.f35134c.remove(weakReference);
                    break;
                }
            }
            activity.getWindow().removeOnFrameMetricsAvailableListener(this.f35135d);
            return this.f35133b;
        }

        @Override // androidx.core.app.FrameMetricsAggregator.FrameMetricsBaseImpl
        /* JADX INFO: renamed from: d */
        public SparseIntArray[] mo26427d() {
            SparseIntArray[] sparseIntArrayArr = this.f35133b;
            this.f35133b = new SparseIntArray[9];
            return sparseIntArrayArr;
        }

        /* JADX INFO: renamed from: e */
        void m26428e(SparseIntArray sparseIntArray, long j3) {
            if (sparseIntArray != null) {
                int i3 = (int) ((500000 + j3) / 1000000);
                if (j3 >= 0) {
                    sparseIntArray.put(i3, sparseIntArray.get(i3) + 1);
                }
            }
        }
    }

    private static class FrameMetricsBaseImpl {
        FrameMetricsBaseImpl() {
        }

        /* JADX INFO: renamed from: a */
        public void mo26424a(Activity activity) {
        }

        /* JADX INFO: renamed from: b */
        public SparseIntArray[] mo26425b() {
            return null;
        }

        /* JADX INFO: renamed from: c */
        public SparseIntArray[] mo26426c(Activity activity) {
            return null;
        }

        /* JADX INFO: renamed from: d */
        public SparseIntArray[] mo26427d() {
            return null;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface MetricType {
    }

    public FrameMetricsAggregator() {
        this(1);
    }

    public FrameMetricsAggregator(int i3) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f35129a = new FrameMetricsApi24Impl(i3);
        } else {
            this.f35129a = new FrameMetricsBaseImpl();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m26420a(Activity activity) {
        this.f35129a.mo26424a(activity);
    }

    /* JADX INFO: renamed from: b */
    public SparseIntArray[] m26421b() {
        return this.f35129a.mo26425b();
    }

    /* JADX INFO: renamed from: c */
    public SparseIntArray[] m26422c(Activity activity) {
        return this.f35129a.mo26426c(activity);
    }

    /* JADX INFO: renamed from: d */
    public SparseIntArray[] m26423d() {
        return this.f35129a.mo26427d();
    }
}
