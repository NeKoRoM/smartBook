package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import java.io.File;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.A1 */
/* JADX INFO: loaded from: classes10.dex */
public final class C23331A1 implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23381C1 f162934a;

    public C23331A1(C23381C1 c23381c1) {
        this.f162934a = c23381c1;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    public final void consume(Object obj) {
        this.f162934a.m144004a((File) obj);
    }
}
