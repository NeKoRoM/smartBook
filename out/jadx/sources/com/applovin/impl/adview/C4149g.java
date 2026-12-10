package com.applovin.impl.adview;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.applovin.impl.adview.g */
/* JADX INFO: loaded from: classes11.dex */
public class C4149g extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private AbstractC4145e f53019a;

    /* JADX INFO: renamed from: b */
    private int f53020b;

    public C4149g(AbstractC4145e.a aVar, Activity activity) {
        super(activity);
        setBackgroundColor(0);
        AbstractC4145e abstractC4145eM45994a = AbstractC4145e.m45994a(aVar, activity);
        this.f53019a = abstractC4145eM45994a;
        addView(abstractC4145eM45994a);
    }

    /* JADX INFO: renamed from: a */
    public void m46015a(int i3, int i4, int i5, int i6) {
        this.f53020b = i3;
        int i7 = i4 + i3 + i5;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i7;
            layoutParams.width = i7;
        } else {
            setLayoutParams(new FrameLayout.LayoutParams(i7, i7));
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i3, i3, i6);
        layoutParams2.setMargins(i5, i5, i5, 0);
        this.f53019a.setLayoutParams(layoutParams2);
        this.f53019a.mo45995a(i3);
    }

    /* JADX INFO: renamed from: a */
    public void m46016a(AbstractC4145e.a aVar) {
        if (aVar == null || aVar == this.f53019a.getStyle()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.f53019a.getLayoutParams();
        removeView(this.f53019a);
        AbstractC4145e abstractC4145eM45994a = AbstractC4145e.m45994a(aVar, getContext());
        this.f53019a = abstractC4145eM45994a;
        addView(abstractC4145eM45994a);
        this.f53019a.setLayoutParams(layoutParams);
        this.f53019a.mo45995a(this.f53020b);
    }
}
