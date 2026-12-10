package com.yandex.mobile.ads.impl;

import com.json.C13672kq;
import java.util.LinkedHashSet;
import java.util.Objects;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.g */
/* JADX INFO: loaded from: classes4.dex */
public final class C21633g {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static C21576f m136499a(@Nullable String str) {
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(C13672kq.f100974d);
            JSONArray jSONArray = jSONObject.getJSONArray("test_ids");
            Intrinsics.m151743i(jSONArray, "getJSONArray(...)");
            LinkedHashSet linkedHashSetM136500a = m136500a(jSONArray);
            Intrinsics.m151741g(string);
            return new C21576f(string, linkedHashSetM136500a);
        } catch (Throwable unused) {
            dl0.m135497b(new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static LinkedHashSet m136500a(JSONArray jSONArray) {
        Object objM150685b;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = jSONArray.length();
        for (int i3 = 0; i3 < length; i3++) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM150685b = Result.m150685b(Boolean.valueOf(linkedHashSet.add(Long.valueOf(jSONArray.getLong(i3)))));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM150685b = Result.m150685b(ResultKt.m150694a(th));
            }
            if (Result.m150688e(objM150685b) != null) {
                Objects.toString(TuplesKt.m150704a(jSONArray.get(i3), LongCompanionObject.f175959a));
                dl0.m135497b(new Object[0]);
            }
        }
        return linkedHashSet;
    }
}
