package com.yandex.mobile.ads.impl;

import androidx.viewpager2.widget.ViewPager2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class z91 extends ViewPager2.OnPageChangeCallback {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final jy0 f161854a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final fy0 f161855b;

    /* JADX INFO: renamed from: c */
    private boolean f161856c;

    public z91(@NotNull jy0 multiBannerEventTracker, @Nullable fy0 fy0Var) {
        Intrinsics.m151744j(multiBannerEventTracker, "multiBannerEventTracker");
        this.f161854a = multiBannerEventTracker;
        this.f161855b = fy0Var;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrollStateChanged(int i3) {
        if (i3 == 0) {
            this.f161856c = false;
        } else {
            if (i3 != 1) {
                return;
            }
            fy0 fy0Var = this.f161855b;
            if (fy0Var != null) {
                fy0Var.m136486a();
            }
            this.f161856c = true;
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i3) {
        if (this.f161856c) {
            this.f161854a.m137874c();
            this.f161856c = false;
        }
    }
}
