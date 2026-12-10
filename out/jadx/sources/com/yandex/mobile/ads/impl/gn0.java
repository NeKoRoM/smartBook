package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.tracker.interaction.model.FalseClick;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class gn0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21380c0 f152861a;

    public /* synthetic */ gn0(hj1 hj1Var) {
        this(hj1Var, new C21380c0(hj1Var));
    }

    public gn0(@NotNull hj1 reporter, @NotNull C21380c0 actionParserProvider) {
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(actionParserProvider, "actionParserProvider");
        this.f152861a = actionParserProvider;
    }

    /* JADX INFO: renamed from: a */
    private static String m136770a(String str, JSONObject jSONObject) throws JSONException, n11 {
        if (!jSONObject.has(str)) {
            return null;
        }
        String strM136244a = fm0.m136244a(jSONObject, "jsonAsset", str, "jsonAttribute", str);
        if (strM136244a == null || strM136244a.length() == 0 || Intrinsics.m151739e(strM136244a, "null")) {
            throw new n11("Native Ad json has not required attributes");
        }
        Intrinsics.m151741g(strM136244a);
        return strM136244a;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final fn0 m136771a(@NotNull JSONObject jsonLink) throws JSONException, n11 {
        ArrayList arrayList;
        Intrinsics.m151744j(jsonLink, "jsonLink");
        JSONArray jSONArrayOptJSONArray = jsonLink.optJSONArray("actions");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList2 = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i3);
                C21380c0 c21380c0 = this.f152861a;
                Intrinsics.m151741g(jSONObject);
                InterfaceC21304b0<?> interfaceC21304b0M134660a = c21380c0.m134660a(jSONObject);
                if (interfaceC21304b0M134660a != null) {
                    arrayList2.add(interfaceC21304b0M134660a.mo134141a(jSONObject));
                }
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        String strM136770a = m136770a("falseClickUrl", jsonLink);
        return new fn0(arrayList, strM136770a != null ? new FalseClick(strM136770a, jsonLink.optLong("falseClickInterval", 0L)) : null, m136770a("trackingUrl", jsonLink), m136770a("url", jsonLink), jsonLink.optLong("clickableDelay", 0L));
    }
}
