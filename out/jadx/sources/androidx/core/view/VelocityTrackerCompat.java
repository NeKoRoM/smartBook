package androidx.core.view;

import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class VelocityTrackerCompat {

    /* JADX INFO: renamed from: a */
    private static Map f35971a = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    private static class Api34Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static float m27851a(VelocityTracker velocityTracker, int i3) {
            return velocityTracker.getAxisVelocity(i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static float m27852b(VelocityTracker velocityTracker, int i3, int i4) {
            return velocityTracker.getAxisVelocity(i3, i4);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static boolean m27853c(VelocityTracker velocityTracker, int i3) {
            return velocityTracker.isAxisSupported(i3);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface VelocityTrackableMotionEventAxis {
    }

    /* JADX INFO: renamed from: a */
    public static void m27846a(VelocityTracker velocityTracker, MotionEvent motionEvent) {
        velocityTracker.addMovement(motionEvent);
        if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
            if (!f35971a.containsKey(velocityTracker)) {
                f35971a.put(velocityTracker, new VelocityTrackerFallback());
            }
            ((VelocityTrackerFallback) f35971a.get(velocityTracker)).m27857a(motionEvent);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m27847b(VelocityTracker velocityTracker, int i3) {
        m27848c(velocityTracker, i3, Float.MAX_VALUE);
    }

    /* JADX INFO: renamed from: c */
    public static void m27848c(VelocityTracker velocityTracker, int i3, float f3) {
        velocityTracker.computeCurrentVelocity(i3, f3);
        VelocityTrackerFallback velocityTrackerFallbackM27850e = m27850e(velocityTracker);
        if (velocityTrackerFallbackM27850e != null) {
            velocityTrackerFallbackM27850e.m27858c(i3, f3);
        }
    }

    /* JADX INFO: renamed from: d */
    public static float m27849d(VelocityTracker velocityTracker, int i3) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api34Impl.m27851a(velocityTracker, i3);
        }
        if (i3 == 0) {
            return velocityTracker.getXVelocity();
        }
        if (i3 == 1) {
            return velocityTracker.getYVelocity();
        }
        VelocityTrackerFallback velocityTrackerFallbackM27850e = m27850e(velocityTracker);
        if (velocityTrackerFallbackM27850e != null) {
            return velocityTrackerFallbackM27850e.m27859d(i3);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: e */
    private static VelocityTrackerFallback m27850e(VelocityTracker velocityTracker) {
        return (VelocityTrackerFallback) f35971a.get(velocityTracker);
    }
}
