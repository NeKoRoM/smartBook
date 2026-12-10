package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes8.dex */
class LayoutState {

    /* JADX INFO: renamed from: b */
    int f46708b;

    /* JADX INFO: renamed from: c */
    int f46709c;

    /* JADX INFO: renamed from: d */
    int f46710d;

    /* JADX INFO: renamed from: e */
    int f46711e;

    /* JADX INFO: renamed from: h */
    boolean f46714h;

    /* JADX INFO: renamed from: i */
    boolean f46715i;

    /* JADX INFO: renamed from: a */
    boolean f46707a = true;

    /* JADX INFO: renamed from: f */
    int f46712f = 0;

    /* JADX INFO: renamed from: g */
    int f46713g = 0;

    LayoutState() {
    }

    /* JADX INFO: renamed from: a */
    boolean m39894a(RecyclerView.State state) {
        int i3 = this.f46709c;
        return i3 >= 0 && i3 < state.m40113b();
    }

    /* JADX INFO: renamed from: b */
    View m39895b(RecyclerView.Recycler recycler) {
        View viewM40092o = recycler.m40092o(this.f46709c);
        this.f46709c += this.f46710d;
        return viewM40092o;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f46708b + ", mCurrentPosition=" + this.f46709c + ", mItemDirection=" + this.f46710d + ", mLayoutDirection=" + this.f46711e + ", mStartLine=" + this.f46712f + ", mEndLine=" + this.f46713g + '}';
    }
}
