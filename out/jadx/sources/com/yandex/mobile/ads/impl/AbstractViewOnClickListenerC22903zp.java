package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractViewOnClickListenerC22903zp implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final jy0 f161983a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final fy0 f161984b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zp$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a extends AbstractViewOnClickListenerC22903zp {

        /* JADX INFO: renamed from: c */
        @NotNull
        private final qy0 f161985c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull qy0 multiBannerSwiper, @NotNull jy0 multiBannerEventTracker, @Nullable fy0 fy0Var) {
            super(multiBannerEventTracker, fy0Var, 0);
            Intrinsics.m151744j(multiBannerSwiper, "multiBannerSwiper");
            Intrinsics.m151744j(multiBannerEventTracker, "multiBannerEventTracker");
            this.f161985c = multiBannerSwiper;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractViewOnClickListenerC22903zp, android.view.View.OnClickListener
        public final void onClick(@Nullable View view) {
            this.f161985c.m140204b();
            super.onClick(view);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zp$b */
    /* JADX INFO: loaded from: classes.dex */
    public static final class b extends AbstractViewOnClickListenerC22903zp {

        /* JADX INFO: renamed from: c */
        @NotNull
        private final qy0 f161986c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull qy0 multiBannerSwiper, @NotNull jy0 multiBannerEventTracker, @Nullable fy0 fy0Var) {
            super(multiBannerEventTracker, fy0Var, 0);
            Intrinsics.m151744j(multiBannerSwiper, "multiBannerSwiper");
            Intrinsics.m151744j(multiBannerEventTracker, "multiBannerEventTracker");
            this.f161986c = multiBannerSwiper;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractViewOnClickListenerC22903zp, android.view.View.OnClickListener
        public final void onClick(@Nullable View view) {
            this.f161986c.m140203a();
            super.onClick(view);
        }
    }

    private AbstractViewOnClickListenerC22903zp(jy0 jy0Var, fy0 fy0Var) {
        this.f161983a = jy0Var;
        this.f161984b = fy0Var;
    }

    public /* synthetic */ AbstractViewOnClickListenerC22903zp(jy0 jy0Var, fy0 fy0Var, int i3) {
        this(jy0Var, fy0Var);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        fy0 fy0Var = this.f161984b;
        if (fy0Var != null) {
            fy0Var.m136486a();
        }
        this.f161983a.m137873b();
    }
}
