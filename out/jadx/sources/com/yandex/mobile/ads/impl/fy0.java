package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import androidx.viewpager2.widget.ViewPager2;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class fy0 {

    /* JADX INFO: renamed from: g */
    static final /* synthetic */ KProperty<Object>[] f152563g = {C22170o9.m139387a(fy0.class, "viewPager", "getViewPager()Landroidx/viewpager2/widget/ViewPager2;", 0)};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final qy0 f152564a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final jy0 f152565b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final uo0 f152566c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final vh1 f152567d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private to0 f152568e;

    /* JADX INFO: renamed from: f */
    private boolean f152569f;

    public fy0(@NotNull ViewPager2 viewPager, @NotNull qy0 multiBannerSwiper, @NotNull jy0 multiBannerEventTracker, @NotNull uo0 jobSchedulerFactory) {
        Intrinsics.m151744j(viewPager, "viewPager");
        Intrinsics.m151744j(multiBannerSwiper, "multiBannerSwiper");
        Intrinsics.m151744j(multiBannerEventTracker, "multiBannerEventTracker");
        Intrinsics.m151744j(jobSchedulerFactory, "jobSchedulerFactory");
        this.f152564a = multiBannerSwiper;
        this.f152565b = multiBannerEventTracker;
        this.f152566c = jobSchedulerFactory;
        this.f152567d = wh1.m142438a(viewPager);
        this.f152569f = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m136486a() {
        m136488b();
        this.f152569f = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m136487a(long j3) {
        Unit unit;
        if (j3 <= 0 || !this.f152569f) {
            return;
        }
        m136488b();
        ViewPager2 viewPager2 = (ViewPager2) this.f152567d.getValue(this, f152563g[0]);
        if (viewPager2 != null) {
            gy0 gy0Var = new gy0(viewPager2, this.f152564a, this.f152565b);
            this.f152566c.getClass();
            to0 to0Var = new to0(new Handler(Looper.getMainLooper()));
            this.f152568e = to0Var;
            to0Var.m141137a(j3, gy0Var);
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            m136488b();
            this.f152569f = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m136488b() {
        to0 to0Var = this.f152568e;
        if (to0Var != null) {
            to0Var.m141136a();
        }
        this.f152568e = null;
    }
}
