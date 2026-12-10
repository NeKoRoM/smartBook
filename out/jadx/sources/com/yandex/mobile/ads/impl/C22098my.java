package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.my */
/* JADX INFO: loaded from: classes11.dex */
public final class C22098my {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final sf0 f155743a;

    public /* synthetic */ C22098my() {
        this(new sf0());
    }

    public C22098my(@NotNull sf0 imageValuesParser) {
        Intrinsics.m151744j(imageValuesParser, "imageValuesParser");
        this.f155743a = imageValuesParser;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C21756hy m139002a(@NotNull JSONObject jsonObject) {
        Intrinsics.m151744j(jsonObject, "jsonObject");
        String strOptString = jsonObject.optString("type");
        String strOptString2 = jsonObject.optString("target");
        String strOptString3 = jsonObject.optString(TtmlNode.TAG_LAYOUT);
        if (strOptString == null || strOptString.length() == 0 || strOptString2 == null || strOptString2.length() == 0 || strOptString3 == null || strOptString3.length() == 0) {
            return null;
        }
        JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray("images");
        ArrayList arrayListM140713a = jSONArrayOptJSONArray != null ? this.f155743a.m140713a(jSONArrayOptJSONArray) : null;
        Intrinsics.m151741g(strOptString);
        Intrinsics.m151741g(strOptString2);
        Intrinsics.m151741g(strOptString3);
        return new C21756hy(strOptString, strOptString2, strOptString3, arrayListM140713a);
    }
}
