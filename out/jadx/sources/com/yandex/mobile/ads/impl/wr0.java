package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class wr0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22695wh f160624a;

    public /* synthetic */ wr0() {
        this(new C22695wh());
    }

    public wr0(@NotNull C22695wh base64Parser) {
        Intrinsics.m151744j(base64Parser, "base64Parser");
        this.f160624a = base64Parser;
    }

    /* JADX INFO: renamed from: a */
    public final Object m142548a(JSONObject jsonValue) throws JSONException, n11 {
        Intrinsics.m151744j(jsonValue, "jsonValue");
        String strM142434a = this.f160624a.m142434a("html", jsonValue);
        float f3 = (float) jsonValue.getDouble("aspectRatio");
        if (f3 == 0.0f) {
            f3 = 1.7777778f;
        }
        return new fq0(strM142434a, f3);
    }
}
