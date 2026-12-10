package com.applovin.impl;

import android.app.Activity;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.Animation;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: renamed from: com.applovin.impl.ar */
/* JADX INFO: loaded from: classes5.dex */
public class C4187ar {

    /* JADX INFO: renamed from: a */
    private final C5018j f53189a;

    /* JADX INFO: renamed from: b */
    private final C5030n f53190b;

    /* JADX INFO: renamed from: c */
    private final View f53191c;

    public C4187ar(View view, C5018j c5018j) {
        this.f53189a = c5018j;
        this.f53190b = c5018j.m52003I();
        this.f53191c = view;
    }

    /* JADX INFO: renamed from: a */
    public long m46316a(AbstractC4618me abstractC4618me) {
        long j3;
        if (C5030n.m52216a()) {
            this.f53190b.m52227a("ViewabilityTracker", "Checking visibility...");
        }
        Point pointM54346b = AbstractC5340z3.m54346b(this.f53191c.getContext());
        if (this.f53191c.isShown()) {
            j3 = 0;
        } else {
            if (C5030n.m52216a()) {
                this.f53190b.m52230b("ViewabilityTracker", "View is hidden");
            }
            j3 = 2;
        }
        if (this.f53191c.getAlpha() < abstractC4618me.m49737f0()) {
            if (C5030n.m52216a()) {
                this.f53190b.m52230b("ViewabilityTracker", "View is transparent");
            }
            j3 |= 4;
        }
        Animation animation = this.f53191c.getAnimation();
        if (animation != null && animation.hasStarted() && !animation.hasEnded()) {
            if (C5030n.m52216a()) {
                this.f53190b.m52230b("ViewabilityTracker", "View is animating");
            }
            j3 |= 8;
        }
        if (this.f53191c.getParent() == null) {
            if (C5030n.m52216a()) {
                this.f53190b.m52230b("ViewabilityTracker", "No parent view found");
            }
            j3 |= 16;
        }
        int iPxToDp = AppLovinSdkUtils.pxToDp(this.f53191c.getContext(), this.f53191c.getWidth());
        if (iPxToDp < Math.min(abstractC4618me.m49743l0(), pointM54346b.x)) {
            if (C5030n.m52216a()) {
                this.f53190b.m52230b("ViewabilityTracker", "View has width (" + iPxToDp + ") below threshold");
            }
            j3 |= 32;
        }
        int iPxToDp2 = AppLovinSdkUtils.pxToDp(this.f53191c.getContext(), this.f53191c.getHeight());
        if (iPxToDp2 < abstractC4618me.m49739h0()) {
            if (C5030n.m52216a()) {
                this.f53190b.m52230b("ViewabilityTracker", "View has height (" + iPxToDp2 + ") below threshold");
            }
            j3 |= 64;
        }
        Rect rect = new Rect(0, 0, pointM54346b.x, pointM54346b.y);
        int[] iArr = {-1, -1};
        this.f53191c.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        Rect rect2 = new Rect(i3, iArr[1], this.f53191c.getWidth() + i3, iArr[1] + this.f53191c.getHeight());
        if (!Rect.intersects(rect, rect2)) {
            if (C5030n.m52216a()) {
                this.f53190b.m52230b("ViewabilityTracker", "Rect (" + rect2 + ") outside of screen's bounds (" + rect + ")");
            }
            j3 |= 128;
        }
        Activity activityM50754b = this.f53189a.m52054e().m50754b();
        if (activityM50754b != null && !AbstractC5363zq.m54539a(this.f53191c, activityM50754b)) {
            if (C5030n.m52216a()) {
                this.f53190b.m52230b("ViewabilityTracker", "View is not in top activity's view hierarchy");
            }
            j3 |= 256;
        }
        if (C5030n.m52216a()) {
            this.f53190b.m52227a("ViewabilityTracker", "Returning flags: " + Long.toBinaryString(j3));
        }
        return j3;
    }
}
