package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class oc2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final tc2 f156245a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final c62 f156246b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final jc2 f156247c;

    public /* synthetic */ oc2(Context context, v32 v32Var) {
        this(context, v32Var, new tc2(v32Var), new c62(), new jc2(context, v32Var));
    }

    public oc2(@NotNull Context context, @NotNull v32 wrapperAd, @NotNull tc2 wrapperConfigurationProvider, @NotNull c62 wrappersProviderFactory, @NotNull jc2 wrappedVideoAdCreator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(wrapperAd, "wrapperAd");
        Intrinsics.m151744j(wrapperConfigurationProvider, "wrapperConfigurationProvider");
        Intrinsics.m151744j(wrappersProviderFactory, "wrappersProviderFactory");
        Intrinsics.m151744j(wrappedVideoAdCreator, "wrappedVideoAdCreator");
        this.f156245a = wrapperConfigurationProvider;
        this.f156246b = wrappersProviderFactory;
        this.f156247c = wrappedVideoAdCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<v32> m139406a(@NotNull List<v32> videoAds) {
        Intrinsics.m151744j(videoAds, "videoAds");
        rc2 rc2VarM141050a = this.f156245a.m141050a();
        if (rc2VarM141050a == null) {
            return videoAds;
        }
        if (!rc2VarM141050a.m140292a()) {
            this.f156246b.getClass();
            videoAds = c62.m134729a(videoAds).m134229a();
        }
        if (!rc2VarM141050a.m140293b()) {
            videoAds = CollectionsKt.m151119f1(videoAds, 1);
        }
        return this.f156247c.m137732a(videoAds);
    }
}
