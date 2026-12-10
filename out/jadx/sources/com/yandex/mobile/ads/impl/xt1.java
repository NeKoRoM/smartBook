package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class xt1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final vt1 f161052a = new vt1();

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22761xg f161053b = new C22761xg();

    @NotNull
    /* JADX INFO: renamed from: a */
    public final wt1 m142826a(@NotNull JSONObject jsonValue) throws JSONException {
        ot1 ot1Var;
        C22693wg c22693wgM142769a;
        ArrayList arrayList;
        xt1 xt1Var = this;
        String str = "jsonValue";
        Intrinsics.m151744j(jsonValue, "jsonValue");
        Object objOpt = jsonValue.opt("ColorWizButton");
        String str2 = objOpt instanceof String ? (String) objOpt : null;
        Object objOpt2 = jsonValue.opt("ColorWizButtonText");
        String str3 = objOpt2 instanceof String ? (String) objOpt2 : null;
        Object objOpt3 = jsonValue.opt("ColorWizBack");
        String str4 = objOpt3 instanceof String ? (String) objOpt3 : null;
        Object objOpt4 = jsonValue.opt("ColorWizBackRight");
        String str5 = objOpt4 instanceof String ? (String) objOpt4 : null;
        JSONObject jSONObjectOptJSONObject = jsonValue.optJSONObject("backgroundColors");
        JSONObject jsonValue2 = jsonValue.optJSONObject("smart-center");
        JSONArray jSONArrayOptJSONArray = jsonValue.optJSONArray("smart-centers");
        if (jsonValue2 != null) {
            xt1Var.f161052a.getClass();
            Intrinsics.m151744j(jsonValue2, "jsonValue");
            ot1Var = new ot1(jsonValue2.getInt("x"), jsonValue2.getInt("y"), jsonValue2.getInt("w"), jsonValue2.getInt("h"));
        } else {
            ot1Var = null;
        }
        if (jSONObjectOptJSONObject != null) {
            xt1Var.f161053b.getClass();
            c22693wgM142769a = C22761xg.m142769a(jSONObjectOptJSONObject);
        } else {
            c22693wgM142769a = null;
        }
        if (jSONArrayOptJSONArray != null) {
            IntRange intRangeU = RangesKt.m151920u(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(intRangeU, 10));
            Iterator<Integer> it = intRangeU.iterator();
            while (it.hasNext()) {
                int iMo2657a = ((IntIterator) it).mo2657a();
                vt1 vt1Var = xt1Var.f161052a;
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(iMo2657a);
                Intrinsics.m151743i(jSONObjectOptJSONObject2, "optJSONObject(...)");
                vt1Var.getClass();
                Intrinsics.m151744j(jSONObjectOptJSONObject2, str);
                arrayList2.add(new ot1(jSONObjectOptJSONObject2.getInt("x"), jSONObjectOptJSONObject2.getInt("y"), jSONObjectOptJSONObject2.getInt("w"), jSONObjectOptJSONObject2.getInt("h")));
                xt1Var = this;
                jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                str = str;
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        return new wt1(str2, str3, str4, str5, c22693wgM142769a, ot1Var, arrayList);
    }
}
