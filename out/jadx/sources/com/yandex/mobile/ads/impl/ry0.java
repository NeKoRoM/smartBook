package com.yandex.mobile.ads.impl;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class ry0 extends w82<ViewPager2, List<? extends mf0>> {

    /* JADX INFO: renamed from: c */
    @NotNull
    private final hf0 f158132c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ry0(@NotNull ViewPager2 viewPager, @NotNull hf0 imageProvider) {
        super(viewPager);
        Intrinsics.m151744j(viewPager, "viewPager");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        this.f158132c = imageProvider;
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final boolean mo133955a(View view, List<? extends mf0> list) {
        ViewPager2 viewPager = (ViewPager2) view;
        List<? extends mf0> imageValues = list;
        Intrinsics.m151744j(viewPager, "viewPager");
        Intrinsics.m151744j(imageValues, "imageValues");
        return viewPager.getAdapter() instanceof oy0;
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: b */
    public final void mo133956b(View view, List<? extends mf0> list) {
        ViewPager2 viewPager = (ViewPager2) view;
        List<? extends mf0> imageValues = list;
        Intrinsics.m151744j(viewPager, "viewPager");
        Intrinsics.m151744j(imageValues, "imageValues");
        viewPager.setAdapter(new oy0(this.f158132c, imageValues));
    }
}
