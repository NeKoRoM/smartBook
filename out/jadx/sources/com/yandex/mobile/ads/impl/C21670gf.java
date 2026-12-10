package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gf */
/* JADX INFO: loaded from: classes6.dex */
public final class C21670gf {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22687we f152773a;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C21670gf(Context context, hj1 hj1Var, gn0 gn0Var, int i3) {
        gn0Var = (i3 & 4) != 0 ? new gn0(hj1Var) : gn0Var;
        this(context, hj1Var, gn0Var, new C22687we(context, hj1Var, gn0Var));
    }

    @JvmOverloads
    public C21670gf(@NotNull Context context, @NotNull hj1 reporter, @NotNull gn0 linkJsonParser, @NotNull C22687we assetJsonParser) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(linkJsonParser, "linkJsonParser");
        Intrinsics.m151744j(assetJsonParser, "assetJsonParser");
        this.f152773a = assetJsonParser;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ArrayList m136681a(@NotNull JSONObject jsonNative) throws JSONException, n11 {
        Intrinsics.m151744j(jsonNative, "jsonNative");
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = jsonNative.getJSONArray("assets");
        int length = jSONArray.length();
        for (int i3 = 0; i3 < length; i3++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i3);
            boolean z2 = jSONObject.getBoolean("required");
            try {
                C22687we c22687we = this.f152773a;
                Intrinsics.m151741g(jSONObject);
                arrayList.add(c22687we.m142397a(jSONObject));
            } catch (Throwable th) {
                if (z2) {
                    throw th;
                }
            }
        }
        return arrayList;
    }
}
