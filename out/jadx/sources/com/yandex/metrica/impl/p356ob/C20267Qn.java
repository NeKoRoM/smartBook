package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.p356ob.InterfaceC19992Fn;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Qn */
/* JADX INFO: loaded from: classes3.dex */
public class C20267Qn<V, M extends InterfaceC19992Fn> implements InterfaceC19992Fn {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final V f146042a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final M f146043b;

    public C20267Qn(@Nullable V v2, @NonNull M m2) {
        this.f146042a = v2;
        this.f146043b = m2;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19992Fn
    /* JADX INFO: renamed from: a */
    public int mo130226a() {
        return this.f146043b.mo130226a();
    }

    @NonNull
    public String toString() {
        return "TrimmingResult{value=" + this.f146042a + ", metaInfo=" + this.f146043b + '}';
    }
}
