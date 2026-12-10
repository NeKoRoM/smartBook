package com.yandex.mobile.ads.impl;

import android.text.Html;
import com.json.C14170v8;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class gm0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final gm0 f152852a = new gm0();

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final Json f152853b = JsonKt.m160446b(null, C21680a.f152854b, 1, null);

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gm0$a */
    /* JADX INFO: loaded from: classes12.dex */
    static final class C21680a extends Lambda implements Function1<JsonBuilder, Unit> {

        /* JADX INFO: renamed from: b */
        public static final C21680a f152854b = new C21680a();

        C21680a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            JsonBuilder Json = (JsonBuilder) obj;
            Intrinsics.m151744j(Json, "$this$Json");
            Json.m160384e(false);
            Json.m160385f(true);
            return Unit.f175455a;
        }
    }

    private gm0() {
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static String m136758a(@NotNull String str, @NotNull JSONObject jSONObject) throws JSONException {
        String strM136244a = fm0.m136244a(jSONObject, "jsonObject", str, C14170v8.h.f104159W, str);
        if (strM136244a == null || strM136244a.length() == 0 || Intrinsics.m151739e("null", strM136244a)) {
            throw new JSONException("Json value can not be null or empty");
        }
        return String.valueOf(Html.fromHtml(strM136244a));
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static Map m136759a(@NotNull JSONObject parent) {
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j("bidding_info", "name");
        JSONObject jSONObjectOptJSONObject = parent.optJSONObject("bidding_info");
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        Map mapD = MapsKt.m151193d();
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        Intrinsics.m151743i(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObjectOptJSONObject.optString(next);
            f152852a.getClass();
            if (strOptString != null && strOptString.length() != 0 && !Intrinsics.m151739e("null", strOptString)) {
                Intrinsics.m151741g(next);
                Intrinsics.m151741g(strOptString);
                mapD.put(next, strOptString);
            }
        }
        return MapsKt.m151192c(mapD);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static Json m136760a() {
        return f152853b;
    }

    @JvmStatic
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final JSONObject m136761a(@NotNull String content) {
        Object objM150685b;
        Intrinsics.m151744j(content, "content");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM150685b = Result.m150685b(new JSONObject(content));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        if (Result.m150690g(objM150685b)) {
            objM150685b = null;
        }
        return (JSONObject) objM150685b;
    }

    @JvmStatic
    @Nullable
    /* JADX INFO: renamed from: b */
    public static final Integer m136762b(@NotNull String name, @NotNull JSONObject jsonObject) {
        Object objM150685b;
        Intrinsics.m151744j(jsonObject, "jsonObject");
        Intrinsics.m151744j(name, "name");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM150685b = Result.m150685b(Integer.valueOf(jsonObject.getInt(name)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        if (Result.m150690g(objM150685b)) {
            objM150685b = null;
        }
        return (Integer) objM150685b;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static List m136763c(@NotNull String name, @NotNull JSONObject parent) {
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(name, "name");
        JSONArray jSONArrayOptJSONArray = parent.optJSONArray(name);
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return null;
        }
        List listC = CollectionsKt.m151031c();
        int length = jSONArrayOptJSONArray.length();
        for (int i3 = 0; i3 < length; i3++) {
            String strOptString = jSONArrayOptJSONArray.optString(i3);
            f152852a.getClass();
            if (strOptString != null && strOptString.length() != 0 && !Intrinsics.m151739e("null", strOptString)) {
                Intrinsics.m151741g(strOptString);
                listC.add(strOptString);
            }
        }
        return CollectionsKt.m151029a(listC);
    }
}
