package androidx.core.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes5.dex */
public class DifferentialMotionFlingController {

    /* JADX INFO: renamed from: a */
    private final Context f35926a;

    /* JADX INFO: renamed from: b */
    private final DifferentialMotionFlingTarget f35927b;

    /* JADX INFO: renamed from: c */
    private final FlingVelocityThresholdCalculator f35928c;

    /* JADX INFO: renamed from: d */
    private final DifferentialVelocityProvider f35929d;

    /* JADX INFO: renamed from: e */
    private VelocityTracker f35930e;

    /* JADX INFO: renamed from: f */
    private float f35931f;

    /* JADX INFO: renamed from: g */
    private int f35932g;

    /* JADX INFO: renamed from: h */
    private int f35933h;

    /* JADX INFO: renamed from: i */
    private int f35934i;

    /* JADX INFO: renamed from: j */
    private final int[] f35935j;

    /* JADX INFO: loaded from: classes10.dex */
    @VisibleForTesting
    interface DifferentialVelocityProvider {
        /* JADX INFO: renamed from: a */
        float mo27725a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i3);
    }

    /* JADX INFO: loaded from: classes4.dex */
    @VisibleForTesting
    interface FlingVelocityThresholdCalculator {
        /* JADX INFO: renamed from: a */
        void mo27726a(Context context, int[] iArr, MotionEvent motionEvent, int i3);
    }

    public DifferentialMotionFlingController(Context context, DifferentialMotionFlingTarget differentialMotionFlingTarget) {
        this(context, differentialMotionFlingTarget, new FlingVelocityThresholdCalculator() { // from class: androidx.core.view.k
            @Override // androidx.core.view.DifferentialMotionFlingController.FlingVelocityThresholdCalculator
            /* JADX INFO: renamed from: a */
            public final void mo27726a(Context context2, int[] iArr, MotionEvent motionEvent, int i3) {
                DifferentialMotionFlingController.m27720c(context2, iArr, motionEvent, i3);
            }
        }, new DifferentialVelocityProvider() { // from class: androidx.core.view.l
            @Override // androidx.core.view.DifferentialMotionFlingController.DifferentialVelocityProvider
            /* JADX INFO: renamed from: a */
            public final float mo27725a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i3) {
                return DifferentialMotionFlingController.m27723f(velocityTracker, motionEvent, i3);
            }
        });
    }

    DifferentialMotionFlingController(Context context, DifferentialMotionFlingTarget differentialMotionFlingTarget, FlingVelocityThresholdCalculator flingVelocityThresholdCalculator, DifferentialVelocityProvider differentialVelocityProvider) {
        this.f35932g = -1;
        this.f35933h = -1;
        this.f35934i = -1;
        this.f35935j = new int[]{Integer.MAX_VALUE, 0};
        this.f35926a = context;
        this.f35927b = differentialMotionFlingTarget;
        this.f35928c = flingVelocityThresholdCalculator;
        this.f35929d = differentialVelocityProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static void m27720c(Context context, int[] iArr, MotionEvent motionEvent, int i3) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = ViewConfigurationCompat.m28084i(context, viewConfiguration, motionEvent.getDeviceId(), i3, motionEvent.getSource());
        iArr[1] = ViewConfigurationCompat.m28083h(context, viewConfiguration, motionEvent.getDeviceId(), i3, motionEvent.getSource());
    }

    /* JADX INFO: renamed from: d */
    private boolean m27721d(MotionEvent motionEvent, int i3) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f35933h == source && this.f35934i == deviceId && this.f35932g == i3) {
            return false;
        }
        this.f35928c.mo27726a(this.f35926a, this.f35935j, motionEvent, i3);
        this.f35933h = source;
        this.f35934i = deviceId;
        this.f35932g = i3;
        return true;
    }

    /* JADX INFO: renamed from: e */
    private float m27722e(MotionEvent motionEvent, int i3) {
        if (this.f35930e == null) {
            this.f35930e = VelocityTracker.obtain();
        }
        return this.f35929d.mo27725a(this.f35930e, motionEvent, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static float m27723f(VelocityTracker velocityTracker, MotionEvent motionEvent, int i3) {
        VelocityTrackerCompat.m27846a(velocityTracker, motionEvent);
        VelocityTrackerCompat.m27847b(velocityTracker, 1000);
        return VelocityTrackerCompat.m27849d(velocityTracker, i3);
    }

    /* JADX INFO: renamed from: g */
    public void m27724g(MotionEvent motionEvent, int i3) {
        boolean zM27721d = m27721d(motionEvent, i3);
        if (this.f35935j[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f35930e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f35930e = null;
                return;
            }
            return;
        }
        float fM27722e = m27722e(motionEvent, i3) * this.f35927b.mo27727a();
        float fSignum = Math.signum(fM27722e);
        if (zM27721d || (fSignum != Math.signum(this.f35931f) && fSignum != 0.0f)) {
            this.f35927b.mo27729c();
        }
        float fAbs = Math.abs(fM27722e);
        int[] iArr = this.f35935j;
        if (fAbs < iArr[0]) {
            return;
        }
        int i4 = iArr[1];
        float fMax = Math.max(-i4, Math.min(fM27722e, i4));
        this.f35931f = this.f35927b.mo27728b(fMax) ? fMax : 0.0f;
    }
}
