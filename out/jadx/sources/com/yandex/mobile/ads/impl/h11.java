package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class h11 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final f62 f153058a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ny0 f153059b;

    public /* synthetic */ h11() {
        this(new f62(), new ny0());
    }

    public h11(@NotNull f62 aspectRatioProvider, @NotNull ny0 multiBannerRatioProvider) {
        Intrinsics.m151744j(aspectRatioProvider, "aspectRatioProvider");
        Intrinsics.m151744j(multiBannerRatioProvider, "multiBannerRatioProvider");
        this.f153058a = aspectRatioProvider;
        this.f153059b = multiBannerRatioProvider;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C21951kr m136873a(@Nullable ms0 ms0Var) {
        C21951kr c21951kr;
        if (ms0Var != null) {
            u32 u32VarM138963c = ms0Var.m138963c();
            List<mf0> listM138961a = ms0Var.m138961a();
            fq0 fq0VarM138962b = ms0Var.m138962b();
            if (u32VarM138963c != null) {
                f62 f62Var = this.f153058a;
                i42<v51> videoAdInfo = u32VarM138963c.m141350a();
                f62Var.getClass();
                Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
                v51 v51VarM137222d = videoAdInfo.m137222d();
                return new C21951kr(v51VarM137222d.getAdHeight() != 0 ? v51VarM137222d.getAdWidth() / v51VarM137222d.getAdHeight() : 1.7777778f);
            }
            if (listM138961a != null && listM138961a.size() > 1) {
                this.f153059b.getClass();
                c21951kr = new C21951kr((float) ny0.m139265a(listM138961a));
            } else if (fq0VarM138962b != null) {
                c21951kr = new C21951kr(fq0VarM138962b.m136272a());
            }
            return c21951kr;
        }
        return null;
    }
}
