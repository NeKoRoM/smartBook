package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class s31 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final r31 f158185a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22617v8 f158186b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final pz0 f158187c;

    public /* synthetic */ s31(lo1 lo1Var) {
        this(lo1Var, new r31(), new C22617v8(), new pz0(lo1Var));
    }

    @JvmOverloads
    public s31(@NotNull lo1 sdkEnvironmentModule, @NotNull r31 nativeGenericAdCreatorProvider, @NotNull C22617v8 adUnitAdNativeVisualBlockCreator, @NotNull pz0 nativeAdBinderConfigurationCreator) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(nativeGenericAdCreatorProvider, "nativeGenericAdCreatorProvider");
        Intrinsics.m151744j(adUnitAdNativeVisualBlockCreator, "adUnitAdNativeVisualBlockCreator");
        Intrinsics.m151744j(nativeAdBinderConfigurationCreator, "nativeAdBinderConfigurationCreator");
        this.f158185a = nativeGenericAdCreatorProvider;
        this.f158186b = adUnitAdNativeVisualBlockCreator;
        this.f158187c = nativeAdBinderConfigurationCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ArrayList m140608a(@NotNull Context context, @NotNull rz0 nativeAdBlock, @NotNull hf0 imageProvider, @NotNull n01 nativeAdFactoriesProvider, @NotNull h80 forceController, @NotNull a01 nativeAdControllers) {
        Context context2 = context;
        Intrinsics.m151744j(context2, "context");
        Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(nativeAdFactoriesProvider, "nativeAdFactoriesProvider");
        Intrinsics.m151744j(forceController, "forceController");
        Intrinsics.m151744j(nativeAdControllers, "nativeAdControllers");
        ArrayList arrayList = new ArrayList();
        List<fz0> listM140599e = nativeAdBlock.m140588c().m140599e();
        p61 p61VarM139009d = nativeAdFactoriesProvider.m139009d();
        for (fz0 fz0Var : listM140599e) {
            o61 o61VarMo137579a = p61VarM139009d.mo137579a(fz0Var);
            g11 g11Var = new g11(context2, fz0Var, imageProvider, o61VarMo137579a);
            p61 p61Var = p61VarM139009d;
            ArrayList arrayList2 = arrayList;
            C21612fj c21612fjM139931a = this.f158187c.m139931a(context, nativeAdBlock, this.f158186b.m141939a(fz0Var), o61VarMo137579a, nativeAdFactoriesProvider, forceController, fz0Var, EnumC22231p8.f156624d);
            q31 q31VarM140231a = this.f158185a.m140231a(fz0Var.m136496g());
            if (q31VarM140231a != null) {
                arrayList2.add(q31VarM140231a.mo135459a(context, fz0Var, g11Var, imageProvider, c21612fjM139931a, nativeAdControllers));
            }
            arrayList = arrayList2;
            p61VarM139009d = p61Var;
            context2 = context;
        }
        return arrayList;
    }
}
