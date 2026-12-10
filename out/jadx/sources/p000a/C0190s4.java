package p000a;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: a.s4 */
/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(m151440c = "spay.sdk.RedirectActivityViewModel", m151441f = "RedirectActivityViewModel.kt", m151442l = {382}, m151443m = "getOrderScreenDataWithPurchase")
public final class C0190s4 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f1035l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0038d3 f1036m;

    /* JADX INFO: renamed from: n */
    public int f1037n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0190s4(C0038d3 c0038d3, Continuation continuation) {
        super(continuation);
        this.f1036m = c0038d3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f1035l = obj;
        this.f1037n |= Integer.MIN_VALUE;
        return C0038d3.m35k(this.f1036m, null, null, this);
    }
}
