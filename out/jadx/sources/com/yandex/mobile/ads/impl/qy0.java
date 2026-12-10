package com.yandex.mobile.ads.impl;

import androidx.viewpager2.widget.ViewPager2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class qy0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final WeakReference<ViewPager2> f157491a;

    public qy0(@NotNull ViewPager2 viewPager) {
        Intrinsics.m151744j(viewPager, "viewPager");
        this.f157491a = new WeakReference<>(viewPager);
    }

    /* JADX INFO: renamed from: a */
    public final void m140203a() {
        ViewPager2 viewPager2 = this.f157491a.get();
        if (viewPager2 != null) {
            viewPager2.m41401l(viewPager2.getCurrentItem() + 1, true);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m140204b() {
        ViewPager2 viewPager2 = this.f157491a.get();
        if (viewPager2 != null) {
            viewPager2.m41401l(viewPager2.getCurrentItem() - 1, true);
        }
    }
}
