package kotlinx.coroutines.selects;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.selects.SelectImplementation", m151441f = "Select.kt", m151442l = {445, 448}, m151443m = "doSelectSuspend")
final class SelectImplementation$doSelectSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f182401l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f182402m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SelectImplementation f182403n;

    /* JADX INFO: renamed from: o */
    int f182404o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SelectImplementation$doSelectSuspend$1(SelectImplementation selectImplementation, Continuation continuation) {
        super(continuation);
        this.f182403n = selectImplementation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f182402m = obj;
        this.f182404o |= Integer.MIN_VALUE;
        return this.f182403n.m159660r(this);
    }
}
