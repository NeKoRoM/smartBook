package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.backport.Function;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.mg */
/* JADX INFO: loaded from: classes3.dex */
public final class C24293mg implements Consumer {

    /* JADX INFO: renamed from: a */
    public final C24563x0 f165352a;

    /* JADX INFO: renamed from: b */
    public final Function f165353b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24319ng f165354c;

    public C24293mg(C24319ng c24319ng, C24563x0 c24563x0, Function<String, C23794T5> function) {
        this.f165354c = c24319ng;
        this.f165352a = c24563x0;
        this.f165353b = function;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void consume(@NonNull String str) {
        C24319ng c24319ng = this.f165354c;
        C24563x0 c24563x0 = this.f165352a;
        String str2 = c24563x0.f165926a;
        String str3 = c24563x0.f165927b;
        int i3 = c24563x0.f165929d;
        Integer numValueOf = Integer.valueOf(i3);
        C24563x0 c24563x1 = this.f165352a;
        String str4 = c24563x1.f165930e;
        C24068e4 c24068e4 = new C24068e4(str2, str3, numValueOf, str4, c24563x1.f165928c);
        C23794T5 c23794t5 = (C23794T5) this.f165353b.apply(str);
        C23409D4 c23409d4 = new C23409D4(new C23978al(), new C23384C4(), null);
        c24319ng.f165424c.m145655a(c24068e4, c23409d4).mo144237a(c23794t5, c23409d4);
        c24319ng.f165424c.m145656a(i3, str3, str4);
    }
}
