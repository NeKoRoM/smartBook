package com.google.android.material.circularreveal;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import com.google.android.material.math.MathUtils;

/* JADX INFO: loaded from: classes2.dex */
public interface CircularRevealWidget extends CircularRevealHelper.Delegate {

    /* JADX INFO: loaded from: classes.dex */
    public static class CircularRevealEvaluator implements TypeEvaluator<RevealInfo> {

        /* JADX INFO: renamed from: b */
        public static final TypeEvaluator f82895b = new CircularRevealEvaluator();

        /* JADX INFO: renamed from: a */
        private final RevealInfo f82896a = new RevealInfo();

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RevealInfo evaluate(float f3, RevealInfo revealInfo, RevealInfo revealInfo2) {
            this.f82896a.m75838b(MathUtils.m77070d(revealInfo.f82899a, revealInfo2.f82899a, f3), MathUtils.m77070d(revealInfo.f82900b, revealInfo2.f82900b, f3), MathUtils.m77070d(revealInfo.f82901c, revealInfo2.f82901c, f3));
            return this.f82896a;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static class CircularRevealProperty extends Property<CircularRevealWidget, RevealInfo> {

        /* JADX INFO: renamed from: a */
        public static final Property f82897a = new CircularRevealProperty("circularReveal");

        private CircularRevealProperty(String str) {
            super(RevealInfo.class, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RevealInfo get(CircularRevealWidget circularRevealWidget) {
            return circularRevealWidget.getRevealInfo();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(CircularRevealWidget circularRevealWidget, RevealInfo revealInfo) {
            circularRevealWidget.setRevealInfo(revealInfo);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class CircularRevealScrimColorProperty extends Property<CircularRevealWidget, Integer> {

        /* JADX INFO: renamed from: a */
        public static final Property f82898a = new CircularRevealScrimColorProperty("circularRevealScrimColor");

        private CircularRevealScrimColorProperty(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer get(CircularRevealWidget circularRevealWidget) {
            return Integer.valueOf(circularRevealWidget.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(CircularRevealWidget circularRevealWidget, Integer num) {
            circularRevealWidget.setCircularRevealScrimColor(num.intValue());
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class RevealInfo {

        /* JADX INFO: renamed from: a */
        public float f82899a;

        /* JADX INFO: renamed from: b */
        public float f82900b;

        /* JADX INFO: renamed from: c */
        public float f82901c;

        private RevealInfo() {
        }

        public RevealInfo(float f3, float f4, float f5) {
            this.f82899a = f3;
            this.f82900b = f4;
            this.f82901c = f5;
        }

        public RevealInfo(RevealInfo revealInfo) {
            this(revealInfo.f82899a, revealInfo.f82900b, revealInfo.f82901c);
        }

        /* JADX INFO: renamed from: a */
        public boolean m75837a() {
            return this.f82901c == Float.MAX_VALUE;
        }

        /* JADX INFO: renamed from: b */
        public void m75838b(float f3, float f4, float f5) {
            this.f82899a = f3;
            this.f82900b = f4;
            this.f82901c = f5;
        }

        /* JADX INFO: renamed from: c */
        public void m75839c(RevealInfo revealInfo) {
            m75838b(revealInfo.f82899a, revealInfo.f82900b, revealInfo.f82901c);
        }
    }

    /* JADX INFO: renamed from: a */
    void mo75812a();

    /* JADX INFO: renamed from: d */
    void mo75815d();

    int getCircularRevealScrimColor();

    RevealInfo getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i3);

    void setRevealInfo(RevealInfo revealInfo);
}
