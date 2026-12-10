package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class be1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ae1 f150361a;

    public /* synthetic */ be1(h12 h12Var) {
        this(h12Var, new ae1(h12Var));
    }

    public be1(@NotNull h12 urlJsonParser, @NotNull ae1 preferredPackageParser) {
        Intrinsics.m151744j(urlJsonParser, "urlJsonParser");
        Intrinsics.m151744j(preferredPackageParser, "preferredPackageParser");
        this.f150361a = preferredPackageParser;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ArrayList m134397a(@Nullable JSONArray jSONArray) throws JSONException, n11 {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(this.f150361a.m133933a(jSONObjectOptJSONObject));
                }
            }
        }
        return arrayList;
    }
}
