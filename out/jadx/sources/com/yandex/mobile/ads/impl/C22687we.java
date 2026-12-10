package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.json.C14170v8;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.we */
/* JADX INFO: loaded from: classes12.dex */
public final class C22687we {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hj1 f160492a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final gn0 f160493b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Context f160494c;

    public C22687we(@NotNull Context context, @NotNull hj1 reporter, @NotNull gn0 linkJsonParser) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(linkJsonParser, "linkJsonParser");
        this.f160492a = reporter;
        this.f160493b = linkJsonParser;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f160494c = applicationContext;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22061me<?> m142397a(@NotNull JSONObject jsonAsset) throws JSONException, n11 {
        InterfaceC22746xe c81Var;
        InterfaceC22746xe ns0Var;
        Intrinsics.m151744j(jsonAsset, "jsonAsset");
        if (!a41.m133830a(jsonAsset, "name", "type", "clickable", "required", "value")) {
            throw new n11("Native Ad json has not required attributes");
        }
        String type = fm0.m136244a(jsonAsset, "jsonAsset", "type", "jsonAttribute", "type");
        if (type == null || type.length() == 0 || Intrinsics.m151739e(type, "null")) {
            throw new n11("Native Ad json has not required attributes");
        }
        Intrinsics.m151741g(type);
        Intrinsics.m151744j(jsonAsset, "jsonAsset");
        Intrinsics.m151744j("name", "jsonAttribute");
        String name = jsonAsset.getString("name");
        if (name == null || name.length() == 0 || Intrinsics.m151739e(name, "null")) {
            throw new n11("Native Ad json has not required attributes");
        }
        Intrinsics.m151741g(name);
        JSONObject jSONObjectOptJSONObject = jsonAsset.optJSONObject("link");
        fn0 fn0VarM136771a = jSONObjectOptJSONObject == null ? null : this.f160493b.m136771a(jSONObjectOptJSONObject);
        Context context = this.f160494c;
        hj1 reporter = this.f160492a;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(type, "type");
        if (Intrinsics.m151739e(name, "close_button")) {
            c81Var = new C21942kn();
        } else {
            if (!Intrinsics.m151739e(name, "feedback")) {
                int iHashCode = type.hashCode();
                if (iHashCode == -1034364087) {
                    if (type.equals("number")) {
                        c81Var = new c81(new el1());
                    }
                    dl0.m135497b(new Object[0]);
                    throw new n11("Native Ad json has not required attributes");
                }
                if (iHashCode == -891985903) {
                    if (type.equals("string")) {
                        c81Var = new dw1();
                    }
                    dl0.m135497b(new Object[0]);
                    throw new n11("Native Ad json has not required attributes");
                }
                if (iHashCode != 100313435) {
                    if (iHashCode == 103772132 && type.equals(C14170v8.h.f104142I0)) {
                        ns0Var = new ns0(context, reporter, new wr0(), new a72(context, reporter), new gf0(new h12()), new sf0());
                    }
                } else if (type.equals("image")) {
                    c81Var = new pf0();
                }
                dl0.m135497b(new Object[0]);
                throw new n11("Native Ad json has not required attributes");
            }
            ns0Var = new f70(new pf0());
            c81Var = ns0Var;
        }
        return new C22061me<>(name, type, c81Var.mo134745a(jsonAsset), fn0VarM136771a, jsonAsset.getBoolean("clickable"), jsonAsset.getBoolean("required"));
    }
}
