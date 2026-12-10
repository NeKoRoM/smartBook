package com.yandex.metrica.impl.p356ob;

import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.C9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C19903C9 {

    /* JADX INFO: renamed from: a */
    private final C20052I8 f144933a;

    public C19903C9(@NotNull C20052I8 c20052i8) {
        this.f144933a = c20052i8;
    }

    /* JADX INFO: renamed from: a */
    public final int m130134a(int i3) {
        JSONObject jSONObjectM130469f = this.f144933a.m130469f();
        if (jSONObjectM130469f != null) {
            return jSONObjectM130469f.optInt(String.valueOf(i3));
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m130135a(int i3, int i4) throws JSONException {
        JSONObject jSONObjectM130469f = this.f144933a.m130469f();
        if (jSONObjectM130469f == null) {
            jSONObjectM130469f = new JSONObject();
        }
        jSONObjectM130469f.put(String.valueOf(i3), i4);
        this.f144933a.m130462b(jSONObjectM130469f);
    }
}
