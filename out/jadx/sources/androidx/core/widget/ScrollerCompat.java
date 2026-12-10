package androidx.core.widget;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.OverScroller;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public final class ScrollerCompat {

    /* JADX INFO: renamed from: a */
    OverScroller f36260a;

    ScrollerCompat(Context context, Interpolator interpolator) {
        this.f36260a = interpolator != null ? new OverScroller(context, interpolator) : new OverScroller(context);
    }

    /* JADX INFO: renamed from: c */
    public static ScrollerCompat m28746c(Context context) {
        return m28747d(context, null);
    }

    /* JADX INFO: renamed from: d */
    public static ScrollerCompat m28747d(Context context, Interpolator interpolator) {
        return new ScrollerCompat(context, interpolator);
    }

    /* JADX INFO: renamed from: a */
    public void m28748a() {
        this.f36260a.abortAnimation();
    }

    /* JADX INFO: renamed from: b */
    public boolean m28749b() {
        return this.f36260a.computeScrollOffset();
    }

    /* JADX INFO: renamed from: e */
    public void m28750e(int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.f36260a.fling(i3, i4, i5, i6, i7, i8, i9, i10);
    }

    /* JADX INFO: renamed from: f */
    public int m28751f() {
        return this.f36260a.getCurrX();
    }

    /* JADX INFO: renamed from: g */
    public int m28752g() {
        return this.f36260a.getCurrY();
    }
}
