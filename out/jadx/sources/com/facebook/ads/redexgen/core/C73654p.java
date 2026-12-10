package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4p */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C73654p extends ViewGroup.MarginLayoutParams {
    public AbstractC738256 A00;
    public boolean A01;
    public boolean A02;
    public final Rect A03;

    public C73654p(int i3, int i4) {
        super(i3, i4);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }

    public C73654p(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }

    public C73654p(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }

    public C73654p(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }

    public C73654p(C73654p c73654p) {
        super((ViewGroup.LayoutParams) c73654p);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }

    public final int A00() {
        return this.A00.A0I();
    }

    public final boolean A01() {
        return this.A00.A0d();
    }

    public final boolean A02() {
        return this.A00.A0a();
    }

    public final boolean A03() {
        return this.A00.A0Z();
    }
}
