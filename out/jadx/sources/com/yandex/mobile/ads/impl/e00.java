package com.yandex.mobile.ads.impl;

import com.json.C14170v8;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
final class e00 extends Lambda implements Function2<JSONObject, EnumC22913zz, Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ f00 f151775b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ List<C22866yz> f151776c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    e00(f00 f00Var, ArrayList arrayList) {
        super(2);
        this.f151775b = f00Var;
        this.f151776c = arrayList;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        JSONObject node = (JSONObject) obj;
        EnumC22913zz type = (EnumC22913zz) obj2;
        Intrinsics.m151744j(node, "node");
        Intrinsics.m151744j(type, "type");
        this.f151775b.getClass();
        String str = null;
        if (node.has("view_name")) {
            Intrinsics.m151744j(node, "<this>");
            Intrinsics.m151744j("view_name", C14170v8.h.f104159W);
            try {
                obj3 = node.get("view_name");
            } catch (JSONException unused) {
                obj3 = null;
            }
            if (obj3 instanceof String) {
                str = (String) obj3;
            }
        }
        if (str != null) {
            this.f151776c.add(new C22866yz(type, str));
        }
        return Unit.f175455a;
    }
}
