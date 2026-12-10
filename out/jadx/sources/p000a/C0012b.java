package p000a;

import io.appmetrica.analytics.impl.C24020c9;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: a.b */
/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(m151440c = "spay.sdk.domain.useCase.ContinuePaymentActionUseCase", m151441f = "ContinuePaymentActionUseCase.kt", m151442l = {32, C24020c9.f164484K}, m151443m = "invoke")
public final class C0012b extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    public C0023c f68l;

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f69m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0023c f70n;

    /* JADX INFO: renamed from: o */
    public int f71o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0012b(C0023c c0023c, Continuation continuation) {
        super(continuation);
        this.f70n = c0023c;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f69m = obj;
        this.f71o |= Integer.MIN_VALUE;
        return this.f70n.m19a(this);
    }
}
