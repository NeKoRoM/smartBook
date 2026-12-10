package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.SharedPreferences;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class q92 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final SharedPreferences f157223a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final o92 f157224b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q92(@NotNull Context context) {
        this(hr1.m137089a(new hr1(), context, "ViewSizeInfoStorage"), new o92());
        Intrinsics.m151744j(context, "context");
    }

    public q92(@NotNull SharedPreferences preferences, @NotNull o92 viewSizeInfoParser) {
        Intrinsics.m151744j(preferences, "preferences");
        Intrinsics.m151744j(viewSizeInfoParser, "viewSizeInfoParser");
        this.f157223a = preferences;
        this.f157224b = viewSizeInfoParser;
    }

    /* JADX INFO: renamed from: b */
    private static String m140006b(s92 s92Var) {
        return s92Var.m140672a() + "-" + s92Var.m140673b();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m140007a(@NotNull s92 viewSizeKey) {
        Intrinsics.m151744j(viewSizeKey, "viewSizeKey");
        return this.f157223a.getString(m140006b(viewSizeKey), null);
    }

    /* JADX INFO: renamed from: a */
    public final void m140008a(@NotNull s92 viewSizeKey, @NotNull n92 viewSizeInfo) {
        Intrinsics.m151744j(viewSizeKey, "viewSizeKey");
        Intrinsics.m151744j(viewSizeInfo, "viewSizeInfo");
        String strM140006b = m140006b(viewSizeKey);
        this.f157224b.getClass();
        Intrinsics.m151744j(viewSizeInfo, "viewSizeInfo");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("width", viewSizeInfo.m139086d().m138820b());
        jSONObject2.put("height", viewSizeInfo.m139086d().m138819a());
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("width", viewSizeInfo.m139084b().m142798b());
        jSONObject3.put("height", viewSizeInfo.m139084b().m142797a());
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        jSONObject4.put("value", viewSizeInfo.m139085c().m135008b().m135534b());
        String strName = viewSizeInfo.m139085c().m135008b().m135533a().name();
        Locale locale = Locale.ROOT;
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
        jSONObject4.put(C14170v8.a.f104004s, lowerCase);
        jSONObject5.put("value", viewSizeInfo.m139085c().m135007a().m135534b());
        String lowerCase2 = viewSizeInfo.m139085c().m135007a().m135533a().name().toLowerCase(locale);
        Intrinsics.m151743i(lowerCase2, "toLowerCase(...)");
        jSONObject5.put(C14170v8.a.f104004s, lowerCase2);
        jSONObject6.put("width", jSONObject4);
        jSONObject6.put("height", jSONObject5);
        JSONObject jSONObject7 = new JSONObject(viewSizeInfo.m139083a());
        jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, jSONObject2);
        jSONObject.put("layout_params", jSONObject3);
        jSONObject.put("measured", jSONObject6);
        jSONObject.put("additional_info", jSONObject7);
        String string = jSONObject.toString();
        Intrinsics.m151743i(string, "toString(...)");
        this.f157223a.edit().putString(strM140006b, string).apply();
    }
}
