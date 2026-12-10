package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.B8 */
/* JADX INFO: loaded from: classes2.dex */
public class C19877B8 extends AbstractC20963r8 {
    public C19877B8(@NonNull C21098w8 c21098w8) {
        this(c21098w8, C20219P0.m130902i().m130928y().m130646a());
    }

    @VisibleForTesting
    C19877B8(@NonNull C21098w8 c21098w8, @NonNull C20027H8 c20027h8) {
        super(c21098w8, c20027h8);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20963r8
    /* JADX INFO: renamed from: a */
    protected long mo130025a() {
        long jOptLong;
        C20027H8 c20027h8M132876f = m132876f();
        synchronized (c20027h8M132876f) {
            jOptLong = c20027h8M132876f.m130597b().optLong("location_id", -1L);
        }
        return jOptLong;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20963r8
    /* JADX INFO: renamed from: b */
    protected void mo130026b(long j3) {
        C20027H8 c20027h8M132876f = m132876f();
        synchronized (c20027h8M132876f) {
            JSONObject jSONObjectPut = c20027h8M132876f.m130597b().put("location_id", j3);
            Intrinsics.m151743i(jSONObjectPut, "getOrLoadData().put(KEY_LOCATION_ID, value)");
            c20027h8M132876f.m130596a(jSONObjectPut);
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20963r8
    @NonNull
    /* JADX INFO: renamed from: e */
    public String mo130027e() {
        return "l_dat";
    }
}
