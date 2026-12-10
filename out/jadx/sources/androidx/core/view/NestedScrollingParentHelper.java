package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes12.dex */
public class NestedScrollingParentHelper {

    /* JADX INFO: renamed from: a */
    private int f35958a;

    /* JADX INFO: renamed from: b */
    private int f35959b;

    public NestedScrollingParentHelper(ViewGroup viewGroup) {
    }

    /* JADX INFO: renamed from: a */
    public int m27824a() {
        return this.f35958a | this.f35959b;
    }

    /* JADX INFO: renamed from: b */
    public void m27825b(View view, View view2, int i3) {
        m27826c(view, view2, i3, 0);
    }

    /* JADX INFO: renamed from: c */
    public void m27826c(View view, View view2, int i3, int i4) {
        if (i4 == 1) {
            this.f35959b = i3;
        } else {
            this.f35958a = i3;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m27827d(View view) {
        m27828e(view, 0);
    }

    /* JADX INFO: renamed from: e */
    public void m27828e(View view, int i3) {
        if (i3 == 1) {
            this.f35959b = 0;
        } else {
            this.f35958a = 0;
        }
    }
}
