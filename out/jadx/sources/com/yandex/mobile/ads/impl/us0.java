package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.monetization.ads.fullscreen.template.view.ExtendedViewContainer;
import com.monetization.ads.nativeads.CustomizableMediaView;
import com.monetization.ads.nativeads.view.pager.MultiBannerControlsContainer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class us0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final py0 f159564a = new py0();

    /* JADX INFO: renamed from: b */
    @NotNull
    private final iy0 f159565b = new iy0();

    /* JADX INFO: renamed from: c */
    @NotNull
    private final hy0 f159566c = new hy0();

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ip1 m141760a(@NotNull C21976l7 adResponse, @NotNull C21645g3 adConfiguration, @NotNull CustomizableMediaView mediaView, @NotNull hf0 imageProvider, @NotNull List imageValues, @NotNull ws0 mediaViewRenderController, @Nullable er1 er1Var) {
        fy0 fy0Var;
        Long lM135951b;
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(imageValues, "imageValues");
        Intrinsics.m151744j(mediaViewRenderController, "mediaViewRenderController");
        Context context = mediaView.getContext();
        ViewPager2 viewPager = new ViewPager2(context);
        Intrinsics.m151741g(context);
        jy0 jy0Var = new jy0(context, adResponse, adConfiguration);
        qy0 qy0Var = new qy0(viewPager);
        long jLongValue = (er1Var == null || (lM135951b = er1Var.m135951b()) == null) ? 0L : lM135951b.longValue();
        if (jLongValue > 0) {
            fy0Var = new fy0(viewPager, qy0Var, jy0Var, new uo0());
            viewPager.addOnAttachStateChangeListener(new my0(fy0Var, jLongValue));
        } else {
            fy0Var = null;
        }
        viewPager.m41398h(new z91(jy0Var, fy0Var));
        MultiBannerControlsContainer multiBannerControlsContainerM137630a = this.f159565b.m137630a(context);
        if (multiBannerControlsContainerM137630a != null) {
            multiBannerControlsContainerM137630a.m116384a(viewPager);
            multiBannerControlsContainerM137630a.setOnClickLeftButtonListener(new AbstractViewOnClickListenerC22903zp.a(qy0Var, jy0Var, fy0Var));
            multiBannerControlsContainerM137630a.setOnClickRightButtonListener(new AbstractViewOnClickListenerC22903zp.b(qy0Var, jy0Var, fy0Var));
        }
        ExtendedViewContainer container = this.f159566c.m137125a(context, imageValues);
        this.f159564a.getClass();
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(viewPager, "viewPager");
        Context context2 = mediaView.getContext();
        Intrinsics.m151743i(context2, "getContext(...)");
        if (!b50.m134218a(context2, a50.f149800e)) {
            mediaView.removeAllViews();
        }
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        container.addView(viewPager, layoutParams);
        if (multiBannerControlsContainerM137630a != null) {
            container.addView(multiBannerControlsContainerM137630a, layoutParams);
        }
        mediaView.addView(container, layoutParams);
        ry0 ry0Var = new ry0(viewPager, imageProvider);
        return new ip1(mediaView, ry0Var, mediaViewRenderController, new x82(ry0Var));
    }
}
