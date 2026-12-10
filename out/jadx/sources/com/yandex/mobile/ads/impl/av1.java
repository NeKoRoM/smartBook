package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class av1 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static String m134102a(@NotNull String sponsoredText, @NotNull C22488t8 adTuneInfo) {
        Intrinsics.m151744j(sponsoredText, "sponsoredText");
        Intrinsics.m151744j(adTuneInfo, "adTuneInfo");
        List listT = CollectionsKt.m151048t(sponsoredText);
        if (!StringsKt.m158041n0(adTuneInfo.m141027a())) {
            listT.add(adTuneInfo.m141027a());
        }
        if (!StringsKt.m158041n0(adTuneInfo.m141029c())) {
            listT.add("erid: " + adTuneInfo.m141029c());
        }
        return CollectionsKt.m151091E0(listT, " · ", null, null, 0, null, null, 62, null);
    }
}
