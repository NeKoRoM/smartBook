package com.yandex.mobile.ads.impl;

import com.json.C14170v8;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public final class l42 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final tj0 f154884a;

    public l42(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f154884a = videoAd;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m138382a() {
        JSONObject jSONObjectM141112d = this.f154884a.m141112d();
        String strOptString = jSONObjectM141112d != null ? jSONObjectM141112d.optString(C14170v8.h.f104186m) : null;
        if (strOptString == null || strOptString.length() <= 0) {
            return null;
        }
        return strOptString;
    }
}
