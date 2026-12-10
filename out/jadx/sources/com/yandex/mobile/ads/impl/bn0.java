package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes4.dex */
public final class bn0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21670gf f150482a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ad2 f150483b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final gn0 f150484c;

    public bn0(@NotNull hj1 reporter, @NotNull C21670gf assetsJsonParser) {
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(assetsJsonParser, "assetsJsonParser");
        this.f150482a = assetsJsonParser;
        this.f150483b = new ad2();
        this.f150484c = new gn0(reporter);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final an0 m134538a(@NotNull XmlPullParser parser) throws JSONException {
        Intrinsics.m151744j(parser, "parser");
        try {
            an0.C21286a c21286a = new an0.C21286a();
            this.f150483b.getClass();
            JSONObject jSONObject = new JSONObject(ad2.m133927c(parser));
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (Intrinsics.m151739e("assets", next)) {
                    c21286a.m134034a(this.f150482a.m136681a(jSONObject));
                } else if (Intrinsics.m151739e("link", next)) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    gn0 gn0Var = this.f150484c;
                    Intrinsics.m151741g(jSONObject2);
                    c21286a.m134033a(gn0Var.m136771a(jSONObject2));
                }
            }
            return c21286a.m134032a();
        } catch (Exception e3) {
            throw new JSONException(e3.getMessage());
        }
    }
}
