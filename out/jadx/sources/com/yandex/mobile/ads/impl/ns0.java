package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.json.C14170v8;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class ns0 implements InterfaceC22746xe<ms0> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final wr0 f155999a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final a72 f156000b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final gf0 f156001c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final sf0 f156002d;

    @JvmOverloads
    public ns0(@NotNull Context context, @NotNull hj1 reporter, @NotNull wr0 mediaParser, @NotNull a72 videoParser, @NotNull gf0 imageParser, @NotNull sf0 imageValuesParser) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(mediaParser, "mediaParser");
        Intrinsics.m151744j(videoParser, "videoParser");
        Intrinsics.m151744j(imageParser, "imageParser");
        Intrinsics.m151744j(imageValuesParser, "imageValuesParser");
        this.f155999a = mediaParser;
        this.f156000b = videoParser;
        this.f156001c = imageParser;
        this.f156002d = imageValuesParser;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22746xe
    /* JADX INFO: renamed from: a */
    public final ms0 mo134745a(JSONObject jsonAsset) throws JSONException, n11 {
        Object objM142548a;
        Object objM136683b;
        Object objM133853a;
        Intrinsics.m151744j(jsonAsset, "jsonAsset");
        if (!jsonAsset.has("value") || jsonAsset.isNull("value")) {
            dl0.m135497b(new Object[0]);
            throw new n11("Native Ad json has not required attributes");
        }
        JSONObject jSONObject = jsonAsset.getJSONObject("value");
        Intrinsics.m151741g(jSONObject);
        wr0 wr0Var = this.f155999a;
        if (!jSONObject.has(C14170v8.h.f104142I0) || jSONObject.isNull(C14170v8.h.f104142I0)) {
            objM142548a = null;
        } else {
            JSONObject jSONObject2 = jSONObject.getJSONObject(C14170v8.h.f104142I0);
            Intrinsics.m151741g(jSONObject2);
            objM142548a = wr0Var.m142548a(jSONObject2);
        }
        fq0 fq0Var = (fq0) objM142548a;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("images");
        List listM140713a = jSONArrayOptJSONArray != null ? this.f156002d.m140713a(jSONArrayOptJSONArray) : null;
        gf0 gf0Var = this.f156001c;
        if (!jSONObject.has("image") || jSONObject.isNull("image")) {
            objM136683b = null;
        } else {
            JSONObject jSONObject3 = jSONObject.getJSONObject("image");
            Intrinsics.m151741g(jSONObject3);
            objM136683b = gf0Var.m136683b(jSONObject3);
        }
        mf0 mf0Var = (mf0) objM136683b;
        if ((listM140713a == null || listM140713a.isEmpty()) && mf0Var != null) {
            listM140713a = CollectionsKt.m151048t(mf0Var);
        }
        a72 a72Var = this.f156000b;
        if (!jSONObject.has("video") || jSONObject.isNull("video")) {
            objM133853a = null;
        } else {
            JSONObject jSONObject4 = jSONObject.getJSONObject("video");
            Intrinsics.m151741g(jSONObject4);
            objM133853a = a72Var.m133853a(jSONObject4);
        }
        u32 u32Var = (u32) objM133853a;
        if (fq0Var != null || ((listM140713a != null && !listM140713a.isEmpty()) || u32Var != null)) {
            return new ms0(fq0Var, u32Var, listM140713a != null ? CollectionsKt.m151143r1(listM140713a) : null);
        }
        dl0.m135497b(new Object[0]);
        throw new n11("Native Ad json has not required attributes");
    }
}
