package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.T9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C23798T9 {
    /* JADX INFO: renamed from: a */
    public static boolean m144622a(JSONObject jSONObject, String str, boolean z2) {
        return ((Boolean) WrapUtils.getOrDefault(jSONObject.has(str) ? Boolean.valueOf(jSONObject.getJSONObject(str).getBoolean("enabled")) : null, Boolean.valueOf(z2))).booleanValue();
    }
}
