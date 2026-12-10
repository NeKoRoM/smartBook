package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.CallbackFlowBuilder", m151441f = "Builders.kt", m151442l = {330}, m151443m = "collectTo")
final class CallbackFlowBuilder$collectTo$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181268l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f181269m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ CallbackFlowBuilder f181270n;

    /* JADX INFO: renamed from: o */
    int f181271o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallbackFlowBuilder$collectTo$1(CallbackFlowBuilder callbackFlowBuilder, Continuation continuation) {
        super(continuation);
        this.f181270n = callbackFlowBuilder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181269m = obj;
        this.f181271o |= Integer.MIN_VALUE;
        return this.f181270n.mo159061g(null, this);
    }
}
