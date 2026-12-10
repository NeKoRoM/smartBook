package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.p356ob.InterfaceC19992Fn;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tb */
/* JADX INFO: loaded from: classes7.dex */
public class C21020tb<R, M extends InterfaceC19992Fn> implements InterfaceC19992Fn {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final R f148774a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final M f148775b;

    public C21020tb(@NonNull R r2, @NonNull M m2) {
        this.f148774a = r2;
        this.f148775b = m2;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19992Fn
    /* JADX INFO: renamed from: a */
    public int mo130226a() {
        return this.f148775b.mo130226a();
    }

    @NonNull
    public String toString() {
        return "Result{result=" + this.f148774a + ", metaInfo=" + this.f148775b + '}';
    }
}
