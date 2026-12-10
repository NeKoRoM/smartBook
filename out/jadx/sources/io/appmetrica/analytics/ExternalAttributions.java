package io.appmetrica.analytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.impl.C23418Dd;
import io.appmetrica.analytics.impl.C23943Za;
import io.appmetrica.analytics.impl.C24263lc;
import io.appmetrica.analytics.impl.C24628zd;
import io.appmetrica.analytics.impl.EnumC23487G9;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ExternalAttributions {
    @NonNull
    public static ExternalAttribution adjust(@Nullable Object obj) {
        return obj == null ? new C24628zd(EnumC23487G9.ADJUST) : new C23418Dd(EnumC23487G9.ADJUST, obj);
    }

    @NonNull
    public static ExternalAttribution airbridge(@Nullable Map<String, String> map) {
        return map == null ? new C24628zd(EnumC23487G9.AIRBRIDGE) : new C24263lc(EnumC23487G9.AIRBRIDGE, map);
    }

    @NonNull
    public static ExternalAttribution appsflyer(@Nullable Map<String, Object> map) {
        return map == null ? new C24628zd(EnumC23487G9.APPSFLYER) : new C24263lc(EnumC23487G9.APPSFLYER, map);
    }

    @NonNull
    public static ExternalAttribution kochava(@Nullable JSONObject jSONObject) {
        return jSONObject == null ? new C24628zd(EnumC23487G9.KOCHAVA) : new C23943Za(EnumC23487G9.KOCHAVA, jSONObject);
    }

    @NonNull
    public static ExternalAttribution singular(@Nullable Map<String, Object> map) {
        return map == null ? new C24628zd(EnumC23487G9.SINGULAR) : new C24263lc(EnumC23487G9.SINGULAR, map);
    }

    @NonNull
    public static ExternalAttribution tenjin(@Nullable Map<String, String> map) {
        return map == null ? new C24628zd(EnumC23487G9.TENJIN) : new C24263lc(EnumC23487G9.TENJIN, map);
    }
}
