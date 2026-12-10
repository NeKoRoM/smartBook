package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.PreloadInfo;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Pe */
/* JADX INFO: loaded from: classes11.dex */
public class C20233Pe {

    /* JADX INFO: renamed from: a */
    @Nullable
    private C20133Le f145911a;

    public C20233Pe(@Nullable PreloadInfo preloadInfo, @NonNull C20066Im c20066Im, boolean z2) {
        if (preloadInfo != null) {
            if (!TextUtils.isEmpty(preloadInfo.getTrackingId())) {
                this.f145911a = new C20133Le(preloadInfo.getTrackingId(), new JSONObject(preloadInfo.getAdditionalParams()), true, z2, EnumC19944E0.APP);
            } else if (c20066Im.m133570c()) {
                c20066Im.m133562a("Required field \"PreloadInfo.trackingId\" is empty!\nThis preload info will be skipped.");
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public JSONObject m130960a(@NonNull JSONObject jSONObject) {
        C20133Le c20133Le = this.f145911a;
        if (c20133Le != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("trackingId", c20133Le.f145596a);
                    jSONObject2.put("additionalParams", c20133Le.f145597b);
                    jSONObject2.put("wasSet", c20133Le.f145598c);
                    jSONObject2.put("autoTracking", c20133Le.f145599d);
                    jSONObject2.put("source", c20133Le.f145600e.m130201a());
                } catch (Throwable unused) {
                }
                jSONObject.put("preloadInfo", jSONObject2);
            } catch (Throwable unused2) {
            }
        }
        return jSONObject;
    }
}
