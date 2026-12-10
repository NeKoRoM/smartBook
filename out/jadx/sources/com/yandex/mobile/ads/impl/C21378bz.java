package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.div.core.DivConfiguration;
import com.yandex.div2.DivData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bz */
/* JADX INFO: loaded from: classes.dex */
public final class C21378bz {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21442cz f150684a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hj1 f150685b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final lt1 f150686c;

    public /* synthetic */ C21378bz(C21442cz c21442cz, hj1 hj1Var) {
        this(c21442cz, hj1Var, new lt1());
    }

    public C21378bz(@NotNull C21442cz divConfigurationProvider, @NotNull hj1 reporter, @NotNull lt1 sliderDivConfigurationCreator) {
        Intrinsics.m151744j(divConfigurationProvider, "divConfigurationProvider");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(sliderDivConfigurationCreator, "sliderDivConfigurationCreator");
        this.f150684a = divConfigurationProvider;
        this.f150685b = reporter;
        this.f150686c = sliderDivConfigurationCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final DivConfiguration m134653a(@NotNull Context context, @NotNull DivData divData, @NotNull k11 nativeAdPrivate) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(divData, "divData");
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        if (!(nativeAdPrivate instanceof ht1)) {
            return this.f150684a.m135164a(context);
        }
        kt1 kt1Var = new kt1(this.f150685b);
        kt1Var.m138313a(divData, (ht1) nativeAdPrivate);
        this.f150686c.getClass();
        return lt1.m138652a(context, kt1Var);
    }
}
