package com.google.android.flexbox;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class FlexLine {

    /* JADX INFO: renamed from: e */
    int f81011e;

    /* JADX INFO: renamed from: f */
    int f81012f;

    /* JADX INFO: renamed from: g */
    int f81013g;

    /* JADX INFO: renamed from: h */
    int f81014h;

    /* JADX INFO: renamed from: i */
    int f81015i;

    /* JADX INFO: renamed from: j */
    float f81016j;

    /* JADX INFO: renamed from: k */
    float f81017k;

    /* JADX INFO: renamed from: l */
    int f81018l;

    /* JADX INFO: renamed from: m */
    int f81019m;

    /* JADX INFO: renamed from: o */
    int f81021o;

    /* JADX INFO: renamed from: p */
    int f81022p;

    /* JADX INFO: renamed from: q */
    boolean f81023q;

    /* JADX INFO: renamed from: r */
    boolean f81024r;

    /* JADX INFO: renamed from: a */
    int f81007a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: b */
    int f81008b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c */
    int f81009c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d */
    int f81010d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: n */
    List f81020n = new ArrayList();

    FlexLine() {
    }

    /* JADX INFO: renamed from: a */
    public int m74396a() {
        return this.f81013g;
    }

    /* JADX INFO: renamed from: b */
    public int m74397b() {
        return this.f81014h;
    }

    /* JADX INFO: renamed from: c */
    public int m74398c() {
        return this.f81014h - this.f81015i;
    }

    /* JADX INFO: renamed from: d */
    void m74399d(View view, int i3, int i4, int i5, int i6) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        this.f81007a = Math.min(this.f81007a, (view.getLeft() - flexItem.mo74382O1()) - i3);
        this.f81008b = Math.min(this.f81008b, (view.getTop() - flexItem.mo74385Z()) - i4);
        this.f81009c = Math.max(this.f81009c, view.getRight() + flexItem.mo74386a2() + i5);
        this.f81010d = Math.max(this.f81010d, view.getBottom() + flexItem.mo74394w0() + i6);
    }
}
