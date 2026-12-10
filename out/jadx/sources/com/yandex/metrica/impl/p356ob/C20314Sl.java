package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Sl */
/* JADX INFO: loaded from: classes4.dex */
public class C20314Sl {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20814ll f146289a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceC20760jl f146290b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceC20787kl f146291c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceC20706hl f146292d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final String f146293e;

    public C20314Sl(@NonNull InterfaceC20814ll interfaceC20814ll, @NonNull InterfaceC20760jl interfaceC20760jl, @NonNull InterfaceC20787kl interfaceC20787kl, @NonNull InterfaceC20706hl interfaceC20706hl, @NonNull String str) {
        this.f146289a = interfaceC20814ll;
        this.f146290b = interfaceC20760jl;
        this.f146291c = interfaceC20787kl;
        this.f146292d = interfaceC20706hl;
        this.f146293e = str;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public JSONObject m131313a(@NonNull Activity activity, @NonNull C20015Gl c20015Gl, @NonNull C20115Kl c20115Kl, @NonNull C20542bl c20542bl, long j3) {
        JSONObject jSONObjectMo130848a = this.f146289a.mo130848a(activity, j3);
        try {
            this.f146291c.mo130804a(jSONObjectMo130848a, new JSONObject(), this.f146293e);
            this.f146291c.mo130804a(jSONObjectMo130848a, this.f146290b.mo131261a(c20015Gl, c20115Kl, c20542bl, (jSONObjectMo130848a.toString().getBytes().length + (this.f146292d.mo130381a(new JSONObject()).toString().getBytes().length - 2)) - 2), this.f146293e);
        } catch (Throwable unused) {
        }
        return jSONObjectMo130848a;
    }
}
