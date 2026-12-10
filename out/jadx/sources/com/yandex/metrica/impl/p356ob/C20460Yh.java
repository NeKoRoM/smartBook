package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Yh */
/* JADX INFO: loaded from: classes5.dex */
class C20460Yh {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20616ec f146854a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final Context f146855b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private String f146856c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private String f146857d;

    /* JADX INFO: renamed from: e */
    private boolean f146858e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private C20262Qi f146859f;

    C20460Yh(@NonNull Context context, @NonNull C20262Qi c20262Qi) {
        this(context, c20262Qi, C20219P0.m130902i().m130923t());
    }

    @VisibleForTesting
    C20460Yh(@NonNull Context context, @NonNull C20262Qi c20262Qi, @NonNull C20616ec c20616ec) {
        this.f146858e = false;
        this.f146855b = context;
        this.f146859f = c20262Qi;
        this.f146854a = c20616ec;
    }

    /* JADX INFO: renamed from: a */
    private void m131686a(@NonNull JSONObject jSONObject, @NonNull String str, @Nullable String str2) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    String m131687a() {
        C20505ac c20505ac;
        C20505ac c20505ac2;
        JSONObject jSONObject = new JSONObject();
        if (!this.f146858e) {
            C20670gc c20670gcM132018a = this.f146854a.m132018a(this.f146855b);
            C20533bc c20533bcM132173a = c20670gcM132018a.m132173a();
            String str = null;
            this.f146856c = (!c20533bcM132173a.m131858a() || (c20505ac2 = c20533bcM132173a.f147087a) == null) ? null : c20505ac2.f146999b;
            C20533bc c20533bcM132174b = c20670gcM132018a.m132174b();
            if (c20533bcM132174b.m131858a() && (c20505ac = c20533bcM132174b.f147087a) != null) {
                str = c20505ac.f146999b;
            }
            this.f146857d = str;
            this.f146858e = true;
        }
        try {
            m131686a(jSONObject, CommonUrlParts.UUID, this.f146859f.m131047V());
            m131686a(jSONObject, "device_id", this.f146859f.m131057i());
            m131686a(jSONObject, "google_aid", this.f146856c);
            m131686a(jSONObject, "huawei_aid", this.f146857d);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m131688a(@NonNull C20262Qi c20262Qi) {
        this.f146859f = c20262Qi;
    }
}
