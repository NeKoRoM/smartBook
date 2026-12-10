package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Vl */
/* JADX INFO: loaded from: classes11.dex */
class C20389Vl implements InterfaceC20841ml {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20215Ol f146620a;

    /* JADX INFO: renamed from: b */
    private final C20364Ul f146621b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Vl$a */
    /* JADX INFO: loaded from: classes12.dex */
    static class a {
        a() {
        }
    }

    @VisibleForTesting
    C20389Vl(@NonNull InterfaceC20215Ol interfaceC20215Ol, @NonNull C20364Ul c20364Ul) {
        this.f146620a = interfaceC20215Ol;
        this.f146621b = c20364Ul;
        c20364Ul.m131463b();
    }

    /* JADX INFO: renamed from: a */
    void m131553a(boolean z2) {
        this.f146621b.m131462a(z2);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20841ml
    public void onError(@NonNull String str) {
        this.f146621b.m131461a();
        this.f146620a.onError(str);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20841ml
    public void onResult(@NonNull JSONObject jSONObject) {
        this.f146621b.m131461a();
        this.f146620a.onResult(jSONObject);
    }
}
