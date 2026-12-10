package com.yandex.metrica.impl.p356ob;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.H0 */
/* JADX INFO: loaded from: classes12.dex */
public class C20019H0 {

    /* JADX INFO: renamed from: a */
    private C20016Gm f145292a = new C20016Gm();

    /* JADX INFO: renamed from: b */
    private C20142Ln f145293b;

    C20019H0(C20142Ln c20142Ln) {
        this.f145293b = c20142Ln;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    String m130389a() {
        if (this.f145292a.isEmpty()) {
            return null;
        }
        return new JSONObject(this.f145292a).toString();
    }

    /* JADX INFO: renamed from: a */
    void m130390a(String str, String str2) {
        this.f145293b.m130732b(this.f145292a, str, str2);
    }
}
