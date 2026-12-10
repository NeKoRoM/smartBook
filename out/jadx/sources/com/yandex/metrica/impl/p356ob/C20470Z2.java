package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Z2 */
/* JADX INFO: loaded from: classes10.dex */
public class C20470Z2 {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final String f146867a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final String f146868b;

    /* JADX INFO: renamed from: c */
    public final boolean f146869c;

    /* JADX INFO: renamed from: d */
    public final int f146870d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public final Long f146871e;

    public C20470Z2(@Nullable String str, @Nullable String str2, boolean z2, int i3, @Nullable Long l2) {
        this.f146867a = str;
        this.f146868b = str2;
        this.f146869c = z2;
        this.f146870d = i3;
        this.f146871e = l2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static JSONArray m131699a(@Nullable Collection<C20470Z2> collection) {
        JSONObject jSONObjectPut;
        JSONArray jSONArray = new JSONArray();
        if (collection != null) {
            for (C20470Z2 c20470z2 : collection) {
                c20470z2.getClass();
                try {
                    jSONObjectPut = new JSONObject().put("mac", c20470z2.f146867a).put("ssid", c20470z2.f146868b).put("signal_strength", c20470z2.f146870d).put("is_connected", c20470z2.f146869c).put("last_visible_offset_seconds", c20470z2.f146871e);
                } catch (Throwable unused) {
                    jSONObjectPut = null;
                }
                if (jSONObjectPut != null) {
                    jSONArray.put(jSONObjectPut);
                }
            }
        }
        return jSONArray;
    }
}
