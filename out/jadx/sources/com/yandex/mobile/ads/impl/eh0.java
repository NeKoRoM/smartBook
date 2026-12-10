package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public final class eh0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final dh0 f151943a;

    public /* synthetic */ eh0() {
        this(new dh0());
    }

    public eh0(@NotNull dh0 installedPackageJsonParser) {
        Intrinsics.m151744j(installedPackageJsonParser, "installedPackageJsonParser");
        this.f151943a = installedPackageJsonParser;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ArrayList m135792a(@NotNull JSONObject jsonObject) throws JSONException, n11 {
        Intrinsics.m151744j(jsonObject, "jsonObject");
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray("installedPackages");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jsonObject2 = jSONArrayOptJSONArray.getJSONObject(i3);
                dh0 dh0Var = this.f151943a;
                Intrinsics.m151741g(jsonObject2);
                dh0Var.getClass();
                Intrinsics.m151744j(jsonObject2, "jsonInstalledPackage");
                if (!a41.m133830a(jsonObject2, "name")) {
                    throw new n11("Native Ad json has not required attributes");
                }
                String strM136244a = fm0.m136244a(jsonObject2, "jsonAsset", "name", "jsonAttribute", "name");
                if (strM136244a == null || strM136244a.length() == 0 || Intrinsics.m151739e(strM136244a, "null")) {
                    throw new n11("Native Ad json has not required attributes");
                }
                Intrinsics.m151741g(strM136244a);
                int i4 = C21850j9.f154107b;
                Intrinsics.m151744j(jsonObject2, "jsonObject");
                Intrinsics.m151744j("minVersion", "jsonAttribute");
                int iOptInt = jsonObject2.optInt("minVersion", 0);
                if (iOptInt < 0) {
                    iOptInt = 0;
                }
                Intrinsics.m151744j(jsonObject2, "jsonObject");
                Intrinsics.m151744j("maxVersion", "jsonAttribute");
                int i5 = Integer.MAX_VALUE;
                int iOptInt2 = jsonObject2.optInt("maxVersion", Integer.MAX_VALUE);
                if (iOptInt2 >= 0) {
                    i5 = iOptInt2;
                }
                arrayList.add(new ch0(iOptInt, i5, strM136244a));
            }
        }
        return arrayList;
    }
}
