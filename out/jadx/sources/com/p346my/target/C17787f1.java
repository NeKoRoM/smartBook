package com.p346my.target;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.my.target.f1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C17787f1 extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final C17836i f128091a;

    /* JADX INFO: renamed from: b */
    public int f128092b;

    /* JADX INFO: renamed from: c */
    public int f128093c;

    public C17787f1(Context context) {
        this(context, null);
    }

    public C17787f1(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C17787f1(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        C17836i c17836i = new C17836i(context);
        this.f128091a = c17836i;
        int iM117156a = C17881ka.m117156a(2, context);
        c17836i.setPadding(iM117156a, iM117156a, iM117156a, iM117156a);
        c17836i.setFixedHeight(C17881ka.m117156a(17, context));
        addView(c17836i);
    }

    /* JADX INFO: renamed from: a */
    public void m116750a(int i3, int i4) {
        this.f128092b = i3;
        this.f128093c = i4;
    }

    @NonNull
    public C17836i getAdChoicesView() {
        return this.f128091a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i3, int i4) {
        int i5 = this.f128092b;
        if (i5 > 0 && this.f128093c > 0) {
            i3 = View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE);
            i4 = View.MeasureSpec.makeMeasureSpec(this.f128093c, 1073741824);
        }
        super.onMeasure(i3, i4);
    }
}
