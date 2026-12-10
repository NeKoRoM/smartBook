package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.re */
/* JADX INFO: loaded from: classes.dex */
public final class C24421re implements ProtobufConverter {

    /* JADX INFO: renamed from: a */
    public final C23492Ge f165643a;

    public C24421re() {
        this(new C23492Ge());
    }

    public C24421re(C23492Ge c23492Ge) {
        this.f165643a = c23492Ge;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23419De fromModel(@NonNull C24473te c24473te) {
        C23419De c23419De = new C23419De();
        if (!TextUtils.isEmpty(c24473te.f165768a)) {
            c23419De.f163113a = c24473te.f165768a;
        }
        c23419De.f163114b = c24473te.f165769b.toString();
        c23419De.f163115c = this.f165643a.fromModel(c24473te.f165770c).intValue();
        return c23419De;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24473te toModel(@NonNull C23419De c23419De) {
        JSONObject jSONObject;
        String str = c23419De.f163113a;
        String str2 = c23419De.f163114b;
        if (TextUtils.isEmpty(str2)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(str2);
            } catch (Throwable unused) {
                jSONObject = new JSONObject();
            }
        }
        return new C24473te(str, jSONObject, this.f165643a.toModel(Integer.valueOf(c23419De.f163115c)));
    }
}
