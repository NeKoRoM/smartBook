package androidx.constraintlayout.motion.utils;

import androidx.constraintlayout.core.motion.utils.SpringStopEngine;
import androidx.constraintlayout.core.motion.utils.StopEngine;
import androidx.constraintlayout.core.motion.utils.StopLogicEngine;
import androidx.constraintlayout.motion.widget.MotionInterpolator;

/* JADX INFO: loaded from: classes6.dex */
public class StopLogic extends MotionInterpolator {

    /* JADX INFO: renamed from: a */
    private StopLogicEngine f33368a;

    /* JADX INFO: renamed from: b */
    private SpringStopEngine f33369b;

    /* JADX INFO: renamed from: c */
    private StopEngine f33370c;

    @Override // androidx.constraintlayout.motion.widget.MotionInterpolator
    /* JADX INFO: renamed from: a */
    public float mo25578a() {
        return this.f33370c.mo24709a();
    }

    /* JADX INFO: renamed from: b */
    public void m25579b(float f3, float f4, float f5, float f6, float f7, float f8) {
        StopLogicEngine stopLogicEngine = this.f33368a;
        this.f33370c = stopLogicEngine;
        stopLogicEngine.m24715d(f3, f4, f5, f6, f7, f8);
    }

    /* JADX INFO: renamed from: c */
    public boolean m25580c() {
        return this.f33370c.mo24710b();
    }

    /* JADX INFO: renamed from: d */
    public void m25581d(float f3, float f4, float f5, float f6, float f7, float f8, float f9, int i3) {
        if (this.f33369b == null) {
            this.f33369b = new SpringStopEngine();
        }
        SpringStopEngine springStopEngine = this.f33369b;
        this.f33370c = springStopEngine;
        springStopEngine.m24711d(f3, f4, f5, f6, f7, f8, f9, i3);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f3) {
        return this.f33370c.getInterpolation(f3);
    }
}
