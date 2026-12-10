package com.yandex.div.internal.util;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.ViewPager;
import com.yandex.div.core.annotations.InternalApi;

/* JADX INFO: loaded from: classes7.dex */
@InternalApi
public class NestedHorizontalScrollCompanion {

    /* JADX INFO: renamed from: a */
    private final View f135702a;

    /* JADX INFO: renamed from: b */
    private boolean f135703b;

    /* JADX INFO: renamed from: c */
    private final float f135704c;

    /* JADX INFO: renamed from: d */
    private float f135705d;

    /* JADX INFO: renamed from: e */
    private float f135706e;

    /* JADX INFO: loaded from: classes3.dex */
    private class NestedScrollPageChangeListener extends ViewPager.SimpleOnPageChangeListener {

        /* JADX INFO: renamed from: a */
        private final ViewPager f135707a;

        /* JADX INFO: renamed from: b */
        private int f135708b;

        /* JADX INFO: renamed from: c */
        private float f135709c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ NestedHorizontalScrollCompanion f135710d;

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: c */
        public void mo41265c(int i3, float f3, int i4) {
            boolean z2 = i3 == this.f135707a.getAdapter().getCount() - 1;
            if ((i3 == 0 || z2) && this.f135708b == 1 && this.f135709c == 0.0f && f3 == 0.0f) {
                this.f135710d.m123545a(true);
            }
            this.f135709c = f3;
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: d */
        public void mo41266d(int i3) {
            this.f135708b = i3;
            if (i3 == 0) {
                this.f135709c = -1.0f;
            }
        }
    }

    public NestedHorizontalScrollCompanion(View view) {
        this(view, m123544d(view));
    }

    NestedHorizontalScrollCompanion(View view, float f3) {
        this.f135702a = view;
        ViewCompat.m27885M0(view, true);
        this.f135704c = f3;
    }

    public NestedHorizontalScrollCompanion(ViewPager viewPager) {
        this(viewPager, m123544d(viewPager));
    }

    /* JADX INFO: renamed from: d */
    private static int m123544d(View view) {
        return ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
    }

    /* JADX INFO: renamed from: a */
    public void m123545a(boolean z2) {
        if (this.f135703b && z2) {
            ViewCompat.m27933k(this.f135702a, 0, 0, 1, 0, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m123546b() {
        this.f135703b = false;
    }

    /* JADX INFO: renamed from: c */
    public void m123547c(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f135705d = motionEvent.getX();
            this.f135706e = motionEvent.getY();
            return;
        }
        if (action != 1) {
            if (action == 2) {
                float fAbs = Math.abs(motionEvent.getX() - this.f135705d);
                float fAbs2 = Math.abs(motionEvent.getY() - this.f135706e);
                if (this.f135703b || fAbs < this.f135704c || fAbs <= fAbs2) {
                    return;
                }
                this.f135703b = true;
                ViewCompat.m27907X0(this.f135702a, 1);
                return;
            }
            if (action != 3) {
                return;
            }
        }
        this.f135703b = false;
        ViewCompat.m27911Z0(this.f135702a);
    }
}
