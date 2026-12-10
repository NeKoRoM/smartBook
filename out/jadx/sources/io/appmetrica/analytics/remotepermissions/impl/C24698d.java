package io.appmetrica.analytics.remotepermissions.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.data.JsonParser;
import java.util.HashSet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.remotepermissions.impl.d */
/* JADX INFO: loaded from: classes.dex */
public final class C24698d implements JsonParser {

    /* JADX INFO: renamed from: a */
    public final String f166330a = "permissions";

    /* JADX INFO: renamed from: b */
    public final String f166331b = "name";

    /* JADX INFO: renamed from: c */
    public final String f166332c = "list";

    /* JADX INFO: renamed from: d */
    public final String f166333d = "enabled";

    @Override // io.appmetrica.analytics.coreapi.internal.data.Parser
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24695a parse(@NotNull JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        HashSet hashSet = new HashSet();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(this.f166330a);
        if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(this.f166332c)) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.optBoolean(this.f166333d)) {
                    String strOptString = jSONObjectOptJSONObject2.optString(this.f166331b);
                    if (!TextUtils.isEmpty(strOptString)) {
                        hashSet.add(strOptString);
                    }
                }
            }
        }
        return new C24695a(hashSet);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final C24695a m146059b(@NotNull JSONObject jSONObject) {
        return (C24695a) JsonParser.DefaultImpls.parseOrNull(this, jSONObject);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Parser
    public final Object parseOrNull(JSONObject jSONObject) {
        return (C24695a) JsonParser.DefaultImpls.parseOrNull(this, jSONObject);
    }
}
