package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ea2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final Map<c22.EnumC21385a, String> f151882a = MapsKt.m151210o(TuplesKt.m150704a(c22.EnumC21385a.f150743d, "Screen is locked"), TuplesKt.m150704a(c22.EnumC21385a.f150744e, "Asset value %s doesn't match view value"), TuplesKt.m150704a(c22.EnumC21385a.f150745f, "No ad view"), TuplesKt.m150704a(c22.EnumC21385a.f150746g, "No valid ads in ad unit"), TuplesKt.m150704a(c22.EnumC21385a.f150747h, "No visible required assets"), TuplesKt.m150704a(c22.EnumC21385a.f150748i, "Ad view is not added to hierarchy"), TuplesKt.m150704a(c22.EnumC21385a.f150749j, "Ad is not visible for percent"), TuplesKt.m150704a(c22.EnumC21385a.f150750k, "Required asset %s is not visible in ad view"), TuplesKt.m150704a(c22.EnumC21385a.f150751l, "Required asset %s is not subview of ad view"), TuplesKt.m150704a(c22.EnumC21385a.f150742c, "Unknown error, that shouldn't happen"), TuplesKt.m150704a(c22.EnumC21385a.f150752m, "Ad view is hidden"), TuplesKt.m150704a(c22.EnumC21385a.f150753n, "View is too small"), TuplesKt.m150704a(c22.EnumC21385a.f150754o, "Visible area of an ad view is too small"));

    @NotNull
    /* JADX INFO: renamed from: a */
    public static String m135736a(@NotNull c22 validationResult) {
        Intrinsics.m151744j(validationResult, "validationResult");
        String strM134691a = validationResult.m134691a();
        String str = f151882a.get(validationResult.m134693b());
        if (str == null) {
            return "Visibility error";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        return C22666w0.m142272a(new Object[]{strM134691a}, 1, str, "format(...)");
    }
}
