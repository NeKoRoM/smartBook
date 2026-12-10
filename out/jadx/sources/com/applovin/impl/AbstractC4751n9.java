package com.applovin.impl;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.applovin.impl.adview.C4149g;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;

/* JADX INFO: renamed from: com.applovin.impl.n9 */
/* JADX INFO: loaded from: classes11.dex */
abstract class AbstractC4751n9 {

    /* JADX INFO: renamed from: a */
    final C5018j f56876a;

    /* JADX INFO: renamed from: b */
    final Activity f56877b;

    /* JADX INFO: renamed from: c */
    final AbstractC4963b f56878c;

    /* JADX INFO: renamed from: d */
    final ViewGroup f56879d;

    /* JADX INFO: renamed from: e */
    final FrameLayout.LayoutParams f56880e;

    AbstractC4751n9(AbstractC4963b abstractC4963b, Activity activity, C5018j c5018j) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
        this.f56880e = layoutParams;
        this.f56878c = abstractC4963b;
        this.f56876a = c5018j;
        this.f56877b = activity;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.f56879d = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: a */
    public void mo50220a(View view) {
        this.f56879d.removeView(view);
    }

    /* JADX INFO: renamed from: a */
    public void mo50221a(C4149g c4149g) {
        if (c4149g == null || c4149g.getParent() != null) {
            return;
        }
        m50222a(this.f56878c.m51774l(), (this.f56878c.m51691A0() ? 3 : 5) | 48, c4149g);
    }

    /* JADX INFO: renamed from: a */
    void m50222a(AbstractC4963b.d dVar, int i3, C4149g c4149g) {
        c4149g.m46015a(dVar.f58160a, dVar.f58164e, dVar.f58163d, i3);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(c4149g.getLayoutParams());
        int i4 = dVar.f58162c;
        layoutParams.setMargins(i4, dVar.f58161b, i4, 0);
        layoutParams.gravity = i3;
        this.f56879d.addView(c4149g, layoutParams);
    }
}
