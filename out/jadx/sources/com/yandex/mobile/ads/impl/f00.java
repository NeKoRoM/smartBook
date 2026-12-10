package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class f00 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final List<String> f152222a = CollectionsKt.m151045q("native_ad_view", "timer_container", "timer_value", "skip_button", "linear_progress_view", "video_progress", "mute_button");

    /* JADX INFO: renamed from: a */
    private static void m136039a(JSONArray jSONArray, EnumC22913zz enumC22913zz, Function2 function2) {
        Object obj;
        int length = jSONArray.length();
        for (int i3 = 0; i3 < length; i3++) {
            Intrinsics.m151744j(jSONArray, "<this>");
            try {
                obj = jSONArray.get(i3);
            } catch (JSONException unused) {
                obj = null;
            }
            if (obj instanceof JSONObject) {
                m136040a((JSONObject) obj, enumC22913zz, function2);
            } else if (obj instanceof JSONArray) {
                m136039a((JSONArray) obj, enumC22913zz, function2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m136040a(JSONObject jSONObject, EnumC22913zz enumC22913zz, Function2 function2) {
        Object obj;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("extensions");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i3);
                if (Intrinsics.m151739e((jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("params")) == null) ? null : jSONObjectOptJSONObject.optString("view_name"), "native_ad_view")) {
                    enumC22913zz = EnumC22913zz.f162085c;
                    break;
                }
            }
        }
        ((e00) function2).invoke(jSONObject, enumC22913zz);
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.m151743i(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Intrinsics.m151741g(key);
            Intrinsics.m151744j(jSONObject, "<this>");
            Intrinsics.m151744j(key, "key");
            try {
                obj = jSONObject.get(key);
            } catch (JSONException unused) {
                obj = null;
            }
            if (obj instanceof JSONObject) {
                m136040a((JSONObject) obj, enumC22913zz, function2);
            } else if (obj instanceof JSONArray) {
                m136039a((JSONArray) obj, enumC22913zz, function2);
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Set<C22866yz> m136041a(@NotNull JSONObject designCard) {
        Intrinsics.m151744j(designCard, "designCard");
        ArrayList arrayList = new ArrayList();
        m136040a(designCard, EnumC22913zz.f162084b, new e00(this, arrayList));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!f152222a.contains(((C22866yz) obj).m143458a())) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.m151147t1(arrayList2);
    }
}
