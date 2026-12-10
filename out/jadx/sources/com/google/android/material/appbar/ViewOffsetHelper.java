package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
class ViewOffsetHelper {

    /* JADX INFO: renamed from: a */
    private final View f82278a;

    /* JADX INFO: renamed from: b */
    private int f82279b;

    /* JADX INFO: renamed from: c */
    private int f82280c;

    /* JADX INFO: renamed from: d */
    private int f82281d;

    /* JADX INFO: renamed from: e */
    private int f82282e;

    /* JADX INFO: renamed from: f */
    private boolean f82283f = true;

    /* JADX INFO: renamed from: g */
    private boolean f82284g = true;

    public ViewOffsetHelper(View view) {
        this.f82278a = view;
    }

    /* JADX INFO: renamed from: a */
    void m74880a() {
        View view = this.f82278a;
        ViewCompat.m27926g0(view, this.f82281d - (view.getTop() - this.f82279b));
        View view2 = this.f82278a;
        ViewCompat.m27924f0(view2, this.f82282e - (view2.getLeft() - this.f82280c));
    }

    /* JADX INFO: renamed from: b */
    public int m74881b() {
        return this.f82279b;
    }

    /* JADX INFO: renamed from: c */
    public int m74882c() {
        return this.f82281d;
    }

    /* JADX INFO: renamed from: d */
    void m74883d() {
        this.f82279b = this.f82278a.getTop();
        this.f82280c = this.f82278a.getLeft();
    }

    /* JADX INFO: renamed from: e */
    public boolean m74884e(int i3) {
        if (!this.f82284g || this.f82282e == i3) {
            return false;
        }
        this.f82282e = i3;
        m74880a();
        return true;
    }

    /* JADX INFO: renamed from: f */
    public boolean m74885f(int i3) {
        if (!this.f82283f || this.f82281d == i3) {
            return false;
        }
        this.f82281d = i3;
        m74880a();
        return true;
    }
}
