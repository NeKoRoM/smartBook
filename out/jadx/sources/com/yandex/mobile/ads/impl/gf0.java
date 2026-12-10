package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class gf0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final h12 f152774a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final xt1 f152775b;

    public /* synthetic */ gf0(h12 h12Var) {
        this(h12Var, new xt1());
    }

    @JvmOverloads
    public gf0(@NotNull h12 urlJsonParser, @NotNull xt1 smartCenterSettingsParser) {
        Intrinsics.m151744j(urlJsonParser, "urlJsonParser");
        Intrinsics.m151744j(smartCenterSettingsParser, "smartCenterSettingsParser");
        this.f152774a = urlJsonParser;
        this.f152775b = smartCenterSettingsParser;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final mf0 m136683b(@NotNull JSONObject imageObject) throws JSONException, n11 {
        wt1 wt1VarM142826a;
        Intrinsics.m151744j(imageObject, "imageObject");
        int i3 = imageObject.getInt("w");
        int i4 = imageObject.getInt("h");
        this.f152774a.getClass();
        String strM136874a = h12.m136874a("url", imageObject);
        if (imageObject.has("smartCenterSettings")) {
            xt1 xt1Var = this.f152775b;
            JSONObject jSONObject = imageObject.getJSONObject("smartCenterSettings");
            Intrinsics.m151743i(jSONObject, "getJSONObject(...)");
            wt1VarM142826a = xt1Var.m142826a(jSONObject);
        } else {
            wt1VarM142826a = null;
        }
        String strOptString = imageObject.optString("sizeType");
        Intrinsics.m151741g(strOptString);
        return new mf0(i3, i4, strM136874a, strOptString.length() > 0 ? strOptString : null, wt1VarM142826a, imageObject.optBoolean("preload", true));
    }
}
