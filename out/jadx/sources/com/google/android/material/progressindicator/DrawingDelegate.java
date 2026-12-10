package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.google.android.material.progressindicator.BaseProgressIndicatorSpec;

/* JADX INFO: loaded from: classes13.dex */
abstract class DrawingDelegate<S extends BaseProgressIndicatorSpec> {

    /* JADX INFO: renamed from: a */
    BaseProgressIndicatorSpec f84040a;

    /* JADX INFO: loaded from: classes12.dex */
    protected static class ActiveIndicator {

        /* JADX INFO: renamed from: a */
        float f84041a;

        /* JADX INFO: renamed from: b */
        float f84042b;

        /* JADX INFO: renamed from: c */
        int f84043c;

        /* JADX INFO: renamed from: d */
        int f84044d;

        protected ActiveIndicator() {
        }
    }

    /* JADX INFO: renamed from: a */
    abstract void mo77236a(Canvas canvas, Rect rect, float f3, boolean z2, boolean z3);

    /* JADX INFO: renamed from: b */
    abstract void mo77237b(Canvas canvas, Paint paint, int i3, int i4);

    /* JADX INFO: renamed from: c */
    abstract void mo77238c(Canvas canvas, Paint paint, ActiveIndicator activeIndicator, int i3);

    /* JADX INFO: renamed from: d */
    abstract void mo77239d(Canvas canvas, Paint paint, float f3, float f4, int i3, int i4, int i5);

    /* JADX INFO: renamed from: e */
    abstract int mo77240e();

    /* JADX INFO: renamed from: f */
    abstract int mo77241f();

    /* JADX INFO: renamed from: g */
    void m77295g(Canvas canvas, Rect rect, float f3, boolean z2, boolean z3) {
        this.f84040a.mo77231c();
        mo77236a(canvas, rect, f3, z2, z3);
    }
}
