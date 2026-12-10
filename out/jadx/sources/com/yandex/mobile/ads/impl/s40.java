package com.yandex.mobile.ads.impl;

import com.json.C13672kq;
import com.monetization.ads.base.tracker.interaction.model.FalseClick;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class s40 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final u40 f158191a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21633g f158192b;

    public /* synthetic */ s40(int i3) {
        this(new u40(), new C21633g());
    }

    public s40(@NotNull u40 falseClickFormatter, @NotNull C21633g abExperimentDataConverter) {
        Intrinsics.m151744j(falseClickFormatter, "falseClickFormatter");
        Intrinsics.m151744j(abExperimentDataConverter, "abExperimentDataConverter");
        this.f158191a = falseClickFormatter;
        this.f158192b = abExperimentDataConverter;
    }

    /* JADX INFO: renamed from: a */
    private static HashMap m140614a(JSONObject jSONObject) {
        HashMap map = new HashMap();
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObject2 = jSONObject.getJSONObject("report_data");
            Iterator<String> itKeys = jSONObject2.keys();
            Intrinsics.m151743i(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.m151741g(next);
                map.put(next, jSONObject2.get(next));
            }
            Result.m150685b(Unit.f175455a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m150685b(ResultKt.m150694a(th));
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a1 A[Catch: all -> 0x00a8, TRY_LEAVE, TryCatch #0 {all -> 0x00a8, blocks: (B:3:0x0001, B:6:0x0006, B:8:0x0027, B:15:0x003c, B:16:0x004d, B:19:0x0052, B:22:0x006c, B:24:0x0086, B:31:0x00a1, B:27:0x009a, B:11:0x0035), top: B:36:0x0001 }] */
    @Nullable
    /* JADX INFO: renamed from: a */
    public final r40 m140615a(@Nullable String str) {
        EnumC21747hq enumC21747hq;
        FalseClick falseClick;
        C22156o0.a aVar;
        try {
            if (str == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            EnumC21747hq.a aVar2 = EnumC21747hq.f153290c;
            String value = jSONObject.getString("ad_type");
            Intrinsics.m151743i(value, "getString(...)");
            aVar2.getClass();
            Intrinsics.m151744j(value, "value");
            EnumC21747hq[] enumC21747hqArrValues = EnumC21747hq.values();
            int length = enumC21747hqArrValues.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    enumC21747hq = null;
                    break;
                }
                EnumC21747hq enumC21747hq2 = enumC21747hqArrValues[i3];
                if (Intrinsics.m151739e(enumC21747hq2.m137087a(), value)) {
                    enumC21747hq = enumC21747hq2;
                    break;
                }
                i3++;
            }
            if (enumC21747hq == null) {
                return null;
            }
            long j3 = jSONObject.getLong("start_time");
            u40 u40Var = this.f158191a;
            String strOptString = jSONObject.optString("false_click");
            u40Var.getClass();
            try {
                if (strOptString == null) {
                    falseClick = null;
                } else {
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    String string = jSONObject2.getString("url");
                    long j4 = jSONObject2.getLong("interval");
                    Intrinsics.m151741g(string);
                    falseClick = new FalseClick(string, j4);
                }
            } catch (JSONException unused) {
            }
            HashMap mapM140614a = m140614a(jSONObject);
            C21633g c21633g = this.f158192b;
            String strOptString2 = jSONObject.optString("ab_experiments");
            c21633g.getClass();
            C21576f c21576fM136499a = C21633g.m136499a(strOptString2);
            for (C22156o0.a aVar3 : C22156o0.a.values()) {
                if (Intrinsics.m151739e(aVar3.m139325a(), jSONObject.getString("type"))) {
                    aVar = aVar3;
                    if (aVar == null) {
                        return null;
                    }
                    return new r40(enumC21747hq, j3, aVar, falseClick, mapM140614a, c21576fM136499a);
                }
            }
            aVar = null;
            if (aVar == null) {
                return null;
            }
            return new r40(enumC21747hq, j3, aVar, falseClick, mapM140614a, c21576fM136499a);
        } catch (Throwable unused2) {
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m140616a(@Nullable r40 r40Var) {
        String string;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ad_type", r40Var.m140235c().m137087a());
        jSONObject.put("start_time", r40Var.m140238f());
        jSONObject.put("type", r40Var.m140234b().m139325a());
        u40 u40Var = this.f158191a;
        FalseClick falseClickM140236d = r40Var.m140236d();
        u40Var.getClass();
        String string2 = null;
        if (falseClickM140236d != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("interval", falseClickM140236d.getInterval());
            jSONObject2.put("url", falseClickM140236d.getUrl());
            string = jSONObject2.toString();
        } else {
            string = null;
        }
        jSONObject.put("false_click", string);
        jSONObject.put("report_data", new JSONObject(r40Var.m140237e()));
        C21633g c21633g = this.f158192b;
        C21576f c21576fM140233a = r40Var.m140233a();
        c21633g.getClass();
        if (c21576fM140233a != null) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(C13672kq.f100974d, c21576fM140233a.m136036a());
            jSONObject3.put("test_ids", c21576fM140233a.m136037b());
            string2 = jSONObject3.toString();
        }
        jSONObject.put("ab_experiments", string2);
        return jSONObject.toString();
    }
}
