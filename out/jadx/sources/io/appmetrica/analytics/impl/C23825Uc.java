package io.appmetrica.analytics.impl;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Uc */
/* JADX INFO: loaded from: classes14.dex */
public final class C23825Uc extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23968ab f163906a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23825Uc(C23968ab c23968ab) {
        super(1);
        this.f163906a = c23968ab;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C23538Ic c23538Ic = (C23538Ic) ((Map.Entry) obj).getValue();
        return c23538Ic.f163378b.parse(this.f163906a);
    }
}
