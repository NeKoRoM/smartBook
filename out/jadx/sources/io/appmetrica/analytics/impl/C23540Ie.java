package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ie */
/* JADX INFO: loaded from: classes6.dex */
public final class C23540Ie implements ProtobufConverter {

    /* JADX INFO: renamed from: a */
    public final C23492Ge f163385a = new C23492Ge();

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23394Ce fromModel(@NonNull C23516He c23516He) {
        C23394Ce c23394Ce = new C23394Ce();
        if (!TextUtils.isEmpty(c23516He.f163348a)) {
            c23394Ce.f163054a = c23516He.f163348a;
        }
        c23394Ce.f163055b = c23516He.f163349b.toString();
        c23394Ce.f163056c = c23516He.f163350c;
        c23394Ce.f163057d = c23516He.f163351d;
        c23394Ce.f163058e = this.f163385a.fromModel(c23516He.f163352e).intValue();
        return c23394Ce;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23516He toModel(@NonNull C23394Ce c23394Ce) {
        JSONObject jSONObject;
        String str = c23394Ce.f163054a;
        String str2 = c23394Ce.f163055b;
        if (TextUtils.isEmpty(str2)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(str2);
            } catch (Throwable unused) {
                jSONObject = new JSONObject();
            }
        }
        return new C23516He(str, jSONObject, c23394Ce.f163056c, c23394Ce.f163057d, this.f163385a.toModel(Integer.valueOf(c23394Ce.f163058e)));
    }
}
