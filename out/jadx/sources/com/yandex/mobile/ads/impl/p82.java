package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class p82 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final o32 f156628a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final xs1 f156629b;

    public /* synthetic */ p82(o32 o32Var) {
        this(o32Var, new xs1());
    }

    @JvmOverloads
    public p82(@NotNull o32 verificationVideoTrackerProvider, @NotNull xs1 skipInfoParser) {
        Intrinsics.m151744j(verificationVideoTrackerProvider, "verificationVideoTrackerProvider");
        Intrinsics.m151744j(skipInfoParser, "skipInfoParser");
        this.f156628a = verificationVideoTrackerProvider;
        this.f156629b = skipInfoParser;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final o82 m139754a(@NotNull Context context, @NotNull i42 videoAdInfo, @NotNull f52 videoAdPosition) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(videoAdPosition, "videoAdPosition");
        l82 l82Var = new l82(context);
        t62 t62Var = new t62(context);
        C22705wo c22705wo = new C22705wo();
        c22705wo.m142471a(new C22208os(videoAdInfo.m137220b(), l82Var, t62Var));
        c22705wo.m142471a(new x52(videoAdInfo.m137225g(), l82Var));
        if2 if2VarMo137761a = this.f156628a.mo137761a(context, videoAdPosition, this.f156629b.m142821a(videoAdInfo.m137220b()), videoAdInfo.m137225g().m141877d());
        if (if2VarMo137761a != null) {
            c22705wo.m142471a(if2VarMo137761a);
        }
        return new o82(c22705wo);
    }
}
