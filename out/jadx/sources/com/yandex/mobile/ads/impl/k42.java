package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public final class k42<T> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final x42<T> f154397a;

    public k42(@NotNull x42<T> videoAdPlaybackInfoCreator) {
        Intrinsics.m151744j(videoAdPlaybackInfoCreator, "videoAdPlaybackInfoCreator");
        this.f154397a = videoAdPlaybackInfoCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final i42<T> m137926a(@NotNull a32 vastVideoAdData, int i3, int i4) {
        Intrinsics.m151744j(vastVideoAdData, "vastVideoAdData");
        v32 v32VarM133788e = vastVideoAdData.m133788e();
        C21625fs c21625fsM133785b = vastVideoAdData.m133785b();
        mr0 mr0VarM133786c = vastVideoAdData.m133786c();
        mu1 mu1VarM133787d = vastVideoAdData.m133787d();
        String strM133789f = vastVideoAdData.m133789f();
        JSONObject jSONObjectM133790g = vastVideoAdData.m133790g();
        return new i42<>(c21625fsM133785b, v32VarM133788e, mr0VarM133786c, this.f154397a.mo142297a(v32VarM133788e, c21625fsM133785b, mr0VarM133786c, new e52(i3, i4 + 1), strM133789f, jSONObjectM133790g), mu1VarM133787d, String.valueOf(oe0.m139413a()), vastVideoAdData.m133784a());
    }
}
