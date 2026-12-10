package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.qn */
/* JADX INFO: loaded from: classes13.dex */
public final class C24404qn implements InterfaceC24378pn {

    /* JADX INFO: renamed from: a */
    public final C24623z8 f165609a;

    public C24404qn() {
        this(new C24623z8());
    }

    public C24404qn(C24623z8 c24623z8) {
        this.f165609a = c24623z8;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24378pn
    @NonNull
    /* JADX INFO: renamed from: a */
    public final byte[] mo144356a(@NonNull C23558J8 c23558j8, @NonNull C23446Eg c23446Eg) {
        if (!((C24123g5) c23446Eg.f163186m).m145163B() && !TextUtils.isEmpty(c23558j8.f163435b)) {
            try {
                JSONObject jSONObject = new JSONObject(c23558j8.f163435b);
                jSONObject.remove("preloadInfo");
                c23558j8.f163435b = jSONObject.toString();
            } catch (Throwable unused) {
            }
        }
        return this.f165609a.mo144356a(c23558j8, c23446Eg);
    }
}
