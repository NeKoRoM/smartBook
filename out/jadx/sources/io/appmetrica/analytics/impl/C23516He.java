package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.He */
/* JADX INFO: loaded from: classes8.dex */
public final class C23516He implements InterfaceC23725Q7 {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final String f163348a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final JSONObject f163349b;

    /* JADX INFO: renamed from: c */
    public final boolean f163350c;

    /* JADX INFO: renamed from: d */
    public final boolean f163351d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final EnumC23701P7 f163352e;

    public C23516He(@Nullable String str, @NonNull JSONObject jSONObject, boolean z2, boolean z3, @NonNull EnumC23701P7 enumC23701P7) {
        this.f163348a = str;
        this.f163349b = jSONObject;
        this.f163350c = z2;
        this.f163351d = z3;
        this.f163352e = enumC23701P7;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C23516He m144220a(@Nullable JSONObject jSONObject) {
        EnumC23701P7 enumC23701P7;
        String strOptStringOrNull = JsonUtils.optStringOrNull(jSONObject, "trackingId");
        JSONObject jSONObjectOptJsonObjectOrDefault = JsonUtils.optJsonObjectOrDefault(jSONObject, "additionalParams", new JSONObject());
        int i3 = 0;
        boolean zOptBooleanOrDefault = JsonUtils.optBooleanOrDefault(jSONObject, "wasSet", false);
        boolean zOptBooleanOrDefault2 = JsonUtils.optBooleanOrDefault(jSONObject, "autoTracking", false);
        String strOptStringOrNull2 = JsonUtils.optStringOrNull(jSONObject, "source");
        EnumC23701P7[] enumC23701P7ArrValues = EnumC23701P7.values();
        int length = enumC23701P7ArrValues.length;
        while (true) {
            if (i3 >= length) {
                enumC23701P7 = null;
                break;
            }
            enumC23701P7 = enumC23701P7ArrValues[i3];
            if (Intrinsics.m151739e(enumC23701P7.f163706a, strOptStringOrNull2)) {
                break;
            }
            i3++;
        }
        return new C23516He(strOptStringOrNull, jSONObjectOptJsonObjectOrDefault, zOptBooleanOrDefault, zOptBooleanOrDefault2, enumC23701P7 == null ? EnumC23701P7.f163701b : enumC23701P7);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23725Q7
    @NonNull
    /* JADX INFO: renamed from: a */
    public final EnumC23701P7 mo144221a() {
        return this.f163352e;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final JSONObject m144222b() {
        if (!this.f163350c) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("trackingId", this.f163348a);
            if (this.f163349b.length() <= 0) {
                return jSONObject;
            }
            jSONObject.put("additionalParams", this.f163349b);
            return jSONObject;
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public final JSONObject m144223c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("trackingId", this.f163348a);
            jSONObject.put("additionalParams", this.f163349b);
            jSONObject.put("wasSet", this.f163350c);
            jSONObject.put("autoTracking", this.f163351d);
            jSONObject.put("source", this.f163352e.f163706a);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public final String toString() {
        return "PreloadInfoState{trackingId='" + this.f163348a + "', additionalParameters=" + this.f163349b + ", wasSet=" + this.f163350c + ", autoTrackingEnabled=" + this.f163351d + ", source=" + this.f163352e + '}';
    }
}
