package com.google.android.material.shape;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ScrollView;

/* JADX INFO: loaded from: classes12.dex */
public class InterpolateOnScrollPositionChangeHelper {

    /* JADX INFO: renamed from: a */
    private View f84262a;

    /* JADX INFO: renamed from: b */
    private MaterialShapeDrawable f84263b;

    /* JADX INFO: renamed from: c */
    private ScrollView f84264c;

    /* JADX INFO: renamed from: d */
    private final int[] f84265d;

    /* JADX INFO: renamed from: e */
    private final int[] f84266e;

    /* JADX INFO: renamed from: com.google.android.material.shape.InterpolateOnScrollPositionChangeHelper$1 */
    /* JADX INFO: loaded from: classes10.dex */
    class ViewTreeObserverOnScrollChangedListenerC107851 implements ViewTreeObserver.OnScrollChangedListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterpolateOnScrollPositionChangeHelper f84267b;

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            this.f84267b.m77516a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m77516a() {
        ScrollView scrollView = this.f84264c;
        if (scrollView == null) {
            return;
        }
        if (scrollView.getChildCount() == 0) {
            throw new IllegalStateException("Scroll bar must contain a child to calculate interpolation.");
        }
        this.f84264c.getLocationInWindow(this.f84265d);
        this.f84264c.getChildAt(0).getLocationInWindow(this.f84266e);
        int top = (this.f84262a.getTop() - this.f84265d[1]) + this.f84266e[1];
        int height = this.f84262a.getHeight();
        int height2 = this.f84264c.getHeight();
        if (top < 0) {
            this.f84263b.m77561b0(Math.max(0.0f, Math.min(1.0f, (top / height) + 1.0f)));
            this.f84262a.invalidate();
            return;
        }
        int i3 = top + height;
        if (i3 > height2) {
            this.f84263b.m77561b0(Math.max(0.0f, Math.min(1.0f, 1.0f - ((i3 - height2) / height))));
            this.f84262a.invalidate();
        } else if (this.f84263b.m77582y() != 1.0f) {
            this.f84263b.m77561b0(1.0f);
            this.f84262a.invalidate();
        }
    }
}
