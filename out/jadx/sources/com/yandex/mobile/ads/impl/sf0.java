package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public final class sf0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final gf0 f158341a;

    public /* synthetic */ sf0() {
        this(new gf0(new h12()));
    }

    public sf0(@NotNull gf0 imageParser) {
        Intrinsics.m151744j(imageParser, "imageParser");
        this.f158341a = imageParser;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ArrayList m140713a(@NotNull JSONArray jsonArray) throws JSONException {
        Intrinsics.m151744j(jsonArray, "jsonArray");
        ArrayList arrayList = new ArrayList();
        int length = jsonArray.length();
        for (int i3 = 0; i3 < length; i3++) {
            gf0 gf0Var = this.f158341a;
            JSONObject jSONObject = jsonArray.getJSONObject(i3);
            Intrinsics.m151743i(jSONObject, "getJSONObject(...)");
            arrayList.add(gf0Var.m136683b(jSONObject));
        }
        return arrayList;
    }
}
