package ru.yoomoney.sdk.kassa.payments.metrics;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.metrics.t */
/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class C27345t implements InterfaceC27343s {

    /* JADX INFO: renamed from: a */
    public final Function0 f192680a;

    /* JADX INFO: renamed from: b */
    public final Function0 f192681b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC27313f0 f192682c;

    public C27345t(C27305c1 getAuthType, C27346t0 getTokenizeScheme, InterfaceC27313f0 reporter) {
        Intrinsics.m151744j(getAuthType, "getAuthType");
        Intrinsics.m151744j(getTokenizeScheme, "getTokenizeScheme");
        Intrinsics.m151744j(reporter, "reporter");
        this.f192680a = getAuthType;
        this.f192681b = getTokenizeScheme;
        this.f192682c = reporter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27343s
    /* JADX INFO: renamed from: a */
    public final void mo167028a() {
        List listE;
        InterfaceC27313f0 interfaceC27313f0 = this.f192682c;
        AbstractC27336o0 abstractC27336o0 = (AbstractC27336o0) this.f192681b.invoke();
        if (abstractC27336o0 == null || (listE = CollectionsKt.m151045q(this.f192680a.invoke(), abstractC27336o0)) == null) {
            listE = CollectionsKt.m151033e(this.f192680a.invoke());
        }
        interfaceC27313f0.mo167020c("screenErrorContract", listE);
    }
}
